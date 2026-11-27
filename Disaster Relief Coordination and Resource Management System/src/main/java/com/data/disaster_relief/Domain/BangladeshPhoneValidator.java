package com.data.disaster_relief.Domain;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BangladeshPhoneValidator implements ConstraintValidator<ValidBangladeshPhone, String> {
    private static final String PHONE_PATTERN = "^(?:\\+8801|01)[3-9]\\d{8}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches(PHONE_PATTERN);
    }
}
