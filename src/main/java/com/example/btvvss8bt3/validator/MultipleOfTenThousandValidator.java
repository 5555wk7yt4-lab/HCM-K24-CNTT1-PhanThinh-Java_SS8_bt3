package com.example.btvvss8bt3.validator;

import com.example.btvvss8bt3.validator.annotation.MultipleOfTenThousand;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator Implementation cho @MultipleOfTenThousand Annotation.
 * 
 * Logic kiểm tra:
 * 1. Null handling: Delegate cho @NotNull (return true nếu null)
 * 2. Min check: withdrawAmount >= 50.000 VNĐ
 * 3. Multiple check: withdrawAmount % 10.000 == 0
 */
public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {
    
    private static final long MIN_AMOUNT = 50_000L;
    private static final long MULTIPLE = 10_000L;
    
    @Override
    public void initialize(MultipleOfTenThousand constraintAnnotation) {
        // Initialization logic (not needed for this case)
    }
    
    @Override
    public boolean isValid(Long withdrawAmount, ConstraintValidatorContext context) {
        // Best Practice: Null handling - delegate to @NotNull
        if (withdrawAmount == null) {
            return true;
        }
        
        // Kiểm tra giá trị < 50.000 hoặc số âm
        if (withdrawAmount < MIN_AMOUNT) {
            addConstraintViolation(context, 
                String.format("Số tiền tối thiểu là 50.000 VNĐ (Bạn nhập: %,d VNĐ)", withdrawAmount));
            return false;
        }
        
        // Kiểm tra bội số 10.000
        if (withdrawAmount % MULTIPLE != 0) {
            long remainder = withdrawAmount % MULTIPLE;
            long validAmount = withdrawAmount - remainder;
            addConstraintViolation(context, 
                String.format("Số tiền phải là bội số của 10.000 VNĐ. " +
                             "Bạn nhập: %,d VNĐ (không hợp lệ). " +
                             "Gợi ý: %,d hoặc %,d VNĐ",
                             withdrawAmount, validAmount, validAmount + MULTIPLE));
            return false;
        }
        
        return true;
    }
    
    /**
     * Helper method: Tự định nghĩa message violation (thay vì dùng default message)
     */
    private void addConstraintViolation(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
               .addConstraintViolation();
    }
}

