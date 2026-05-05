package com.example.btvvss8bt3.validator.annotation;

import com.example.btvvss8bt3.validator.MultipleOfTenThousandValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Custom Annotation để validate số tiền rút về ngân hàng.
 * Đảm bảo số tiền:
 * 1. Không được null
 * 2. Phải >= 50.000 VNĐ
 * 3. Phải là bội số của 10.000 VNĐ
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Documented
public @interface MultipleOfTenThousand {
    
    String message() default "Số tiền phải là bội số của 10.000 VNĐ và tối thiểu 50.000 VNĐ";
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
}

