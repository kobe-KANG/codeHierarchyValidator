package hello.codehierarchyvalidator.validator;

import hello.codehierarchyvalidator.aop.CodeHierarchy;
import hello.codehierarchyvalidator.aop.CodeUsable;
import hello.codehierarchyvalidator.dto.CodeDto;
import hello.codehierarchyvalidator.service.CodeQueryService;
import hello.codehierarchyvalidator.vo.CodeId;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ReflectionUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.*;

public class CodeHierarchyValidator implements ConstraintValidator<CodeHierarchy, Object> {

    private final CodeQueryService codeQueryService;
    private String codeHierarchyViolationMessage;

    @Autowired
    public CodeHierarchyValidator(CodeQueryService codeQueryService) {
        super();
        this.codeQueryService = codeQueryService;
    }

    @Override
    public void initialize(CodeHierarchy codeHierarchy) {
        this.codeHierarchyViolationMessage = codeHierarchy.message();
    }

    @Override
    public boolean isValid(Object obj, ConstraintValidatorContext context) {
        List<String> errors = new ArrayList<>();
        CodeHierarchy.Rule[] rules = obj.getClass().getAnnotation(CodeHierarchy.class).value();
        Map<String, CodeUsable> codes = getAnnotatedFields(obj.getClass(), CodeUsable.class);

        // 1. CodeUsable 어노테이션 붙어있는 대상 필드 리스트 가져오기
        // 2. rule 별로 iteration
        //  - 하위 코드의 상위 계층 가져오기
        //  - parent 필드의 값이 가져온 상위 계층과 일치하는지 확인

        for (CodeHierarchy.Rule rule : rules) {
            CodeUsable parentCodeAnno = codes.get(rule.parentName());
            CodeUsable childCodeAnno = codes.get(rule.childName());
            String parentVal = getCodeVal(obj, rule.parentName());
            String childVal = getCodeVal(obj, rule.childName());

            if(parentCodeAnno.nullable())
                throw new IllegalStateException("코드 계층 검증 적용 시 상위 코드에 nullable로 설정할 수 없습니다.");

            if(childCodeAnno.nullable() && StringUtils.isBlank(childVal))
                return true;

            CodeDto childCode = codeQueryService.findById(CodeId.builder()
                    .codeGroup(childCodeAnno.codeId())
                    .codeVal(childVal)
                    .build());

            if(!Objects.equals(parentCodeAnno.codeId(), childCode.getParentCodeId()))
                throw new IllegalStateException("상위 코드의 그룹 정보가 일치하지 않습니다.");

            if(!Objects.equals(parentVal, childCode.getParentCodeVal()))
                errors.add("PARENT_CODE_ID : " + parentCodeAnno.codeId() + ", " +
                        "EXPECTED : " + childCode.getParentCodeVal() + ", " +
                        "ACTUAL : " + parentVal);
        }

        if(!errors.isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    codeHierarchyViolationMessage.concat(errors.toString()))
                    .addConstraintViolation();
            return false;
        }

        return true;
    }

    private String getCodeVal(Object obj, String fieldName) {
        Field f = ReflectionUtils.findField(obj.getClass(), fieldName);
        if (f == null) throw new IllegalArgumentException("CodeHierarchy에 작성된 필드를 찾을 수 없습니다.");
        ReflectionUtils.makeAccessible(f);
        return (String)ReflectionUtils.getField(f, obj);
    }

    private <A extends Annotation> Map<String, A> getAnnotatedFields(Class<?> clazz, Class<A> annoType) {
        var map = new HashMap<String, A>();
        ReflectionUtils.doWithFields(clazz, field -> {
            if (field.isAnnotationPresent(annoType)) {
                ReflectionUtils.makeAccessible(field);
                map.put(field.getName(), field.getAnnotation(annoType));
            }
        });
        return map;
    }

}