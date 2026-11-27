package com.data.disaster_relief.Domain;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

public class RoleValidator implements ConstraintValidator<ValidRole, String> {
    private static final Set<String> ALLOWED_ROLES = Set.of("CITIZEN", "RELIEF_COORDINATOR", "ADMINISTRATOR");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && ALLOWED_ROLES.contains(value.toUpperCase());
    }
}
