package com.example.btvvss8bt3.validator;

import com.example.btvvss8bt3.dto.WithdrawRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Class: Kiểm tra Custom Validator @MultipleOfTenThousand
 * Test các case: Valid, Below Min, Not Multiple, Null, Negative
 */
@DisplayName("WithdrawRequest Validation Tests")
public class MultipleOfTenThousandValidatorTest {
    
    private static Validator validator;
    
    @BeforeAll
    public static void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }
    
    @Test
    @DisplayName("✅ Valid: 50.000 VNĐ (Min, Multiple)")
    public void testValidMinAmount() {
        WithdrawRequest request = new WithdrawRequest(50_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertTrue(violations.isEmpty(), "50.000 VNĐ phải hợp lệ");
    }
    
    @Test
    @DisplayName("✅ Valid: 100.000 VNĐ")
    public void testValidAmount100k() {
        WithdrawRequest request = new WithdrawRequest(100_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertTrue(violations.isEmpty(), "100.000 VNĐ phải hợp lệ");
    }
    
    @Test
    @DisplayName("✅ Valid: 1.000.000 VNĐ")
    public void testValidLargeAmount() {
        WithdrawRequest request = new WithdrawRequest(1_000_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertTrue(violations.isEmpty(), "1.000.000 VNĐ phải hợp lệ");
    }
    
    @Test
    @DisplayName("❌ Invalid: 30.000 VNĐ (Dưới mức tối thiểu)")
    public void testBelowMinimumAmount() {
        WithdrawRequest request = new WithdrawRequest(30_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "30.000 VNĐ phải không hợp lệ");
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("50.000")),
                "Message phải chứa cảnh báo 50.000");
    }
    
    @Test
    @DisplayName("❌ Invalid: 55.000 VNĐ (Không phải bội số 10.000)")
    public void testNotMultipleAmount() {
        WithdrawRequest request = new WithdrawRequest(55_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "55.000 VNĐ phải không hợp lệ");
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("bội số")),
                "Message phải chứa cảnh báo bội số");
    }
    
    @Test
    @DisplayName("❌ Invalid: 99.999 VNĐ (Không phải bội số 10.000)")
    public void testNotMultiple99999() {
        WithdrawRequest request = new WithdrawRequest(99_999L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "99.999 VNĐ phải không hợp lệ");
    }
    
    @Test
    @DisplayName("❌ Invalid: -50.000 VNĐ (Số âm - Bẫy dữ liệu)")
    public void testNegativeAmount() {
        WithdrawRequest request = new WithdrawRequest(-50_000L, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "-50.000 VNĐ phải không hợp lệ");
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("50.000")),
                "Message phải chỉ ra số tiền phải >= 50.000");
    }
    
    @Test
    @DisplayName("❌ Invalid: null withdrawAmount (Bẫy dữ liệu)")
    public void testNullWithdrawAmount() {
        WithdrawRequest request = new WithdrawRequest(null, "VCCB");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "null withdrawAmount phải không hợp lệ");
        assertTrue(violations.stream()
                .anyMatch(v -> v.getMessage().contains("không được để trống")),
                "Message phải chỉ ra không được null");
    }
    
    @Test
    @DisplayName("❌ Invalid: null bankId")
    public void testNullBankId() {
        WithdrawRequest request = new WithdrawRequest(100_000L, null);
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "null bankId phải không hợp lệ");
    }
    
    @Test
    @DisplayName("✅ Valid: 150.000 VNĐ (Edge case)")
    public void testValidEdgeCase() {
        WithdrawRequest request = new WithdrawRequest(150_000L, "BIDV");
        Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(request);
        
        assertTrue(violations.isEmpty(), "150.000 VNĐ phải hợp lệ");
    }
    
    // Helper method để in chi tiết violations
    private void printViolations(Set<ConstraintViolation<WithdrawRequest>> violations) {
        violations.forEach(v -> {
            System.out.println("Field: " + v.getPropertyPath() + 
                             " | Message: " + v.getMessage() + 
                             " | Value: " + v.getInvalidValue());
        });
    }
}

