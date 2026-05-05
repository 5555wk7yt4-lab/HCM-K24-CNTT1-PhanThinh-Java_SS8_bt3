package com.example.btvvss8bt3.dto;

import com.example.btvvss8bt3.validator.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO: Withdraw Request
 * Đại diện cho yêu cầu rút tiền về ngân hàng liên kết từ client.
 * 
 * Validation Rules:
 * - withdrawAmount: không null, >= 50.000, bội số 10.000
 * - bankId: không null, không trống
 */
public class WithdrawRequest {
    
    @NotNull(message = "Số tiền rút không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;
    
    @NotNull(message = "ID ngân hàng không được để trống")
    @NotBlank(message = "ID ngân hàng không được để trống")
    private String bankId;
    
    // Constructor
    public WithdrawRequest() {
    }
    
    public WithdrawRequest(Long withdrawAmount, String bankId) {
        this.withdrawAmount = withdrawAmount;
        this.bankId = bankId;
    }
    
    // Getters & Setters
    public Long getWithdrawAmount() {
        return withdrawAmount;
    }
    
    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
    
    public String getBankId() {
        return bankId;
    }
    
    public void setBankId(String bankId) {
        this.bankId = bankId;
    }
    
    @Override
    public String toString() {
        return "WithdrawRequest{" +
                "withdrawAmount=" + withdrawAmount +
                ", bankId='" + bankId + '\'' +
                '}';
    }
}

