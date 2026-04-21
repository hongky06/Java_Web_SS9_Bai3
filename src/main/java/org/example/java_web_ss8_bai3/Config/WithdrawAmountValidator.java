package org.example.java_web_ss8_bai3.Config;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class WithdrawAmountValidator implements ConstraintValidator<WithdrawAmountConstraint, Long> {
    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return value >= 50000 && value % 10000 == 0;
    }
}