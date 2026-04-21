package org.example.java_web_ss8_bai3.Config;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = WithdrawAmountValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface WithdrawAmountConstraint {
    String message() default "Số tiền phải >= 50.000đ và là bội số của 10.000đ";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}