package com.data.disaster_relief.Domain;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Constraint(validatedBy = RoleValidator.class)
@Target({FIELD, ANNOTATION_TYPE})
@Retention(RUNTIME)
public @interface ValidRole {
    String message() default "Role must be one of CITIZEN, RELIEF_COORDINATOR or ADMINISTRATOR";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
