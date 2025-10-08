package hello.codehierarchyvalidator.aop;

import hello.codehierarchyvalidator.validator.CodeHierarchyValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface CodeUsable {
    String codeId();

    boolean nullable() default true;

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
