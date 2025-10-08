package hello.codehierarchyvalidator.aop;

import hello.codehierarchyvalidator.validator.CodeHierarchyValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = CodeHierarchyValidator.class)
public @interface CodeHierarchy {
    Rule[] value();

    String message() default "코드 계층이 유효하지 않습니다.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    @Target({}) // 컨테이너의 원소 타입임을 명시
    @Retention(RetentionPolicy.RUNTIME)
    @interface Rule {
        String parentName();
        String childName();
    }
}
