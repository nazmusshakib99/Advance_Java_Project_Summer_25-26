package com.data.disaster_relief.Domain;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;


@Constraint(validatedBy = BangladeshPhoneValidator.class)
@Target({FIELD, ANNOTATION_TYPE})
@Retention(RUNTIME)
public @interface ValidBangladeshPhone {
    String message() default "Please provide a valid Bangladesh mobile number";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}