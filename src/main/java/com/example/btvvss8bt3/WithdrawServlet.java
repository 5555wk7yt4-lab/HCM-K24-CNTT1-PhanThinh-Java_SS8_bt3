package com.example.btvvss8bt3;

import com.example.btvvss8bt3.dto.WithdrawRequest;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Servlet: Xử lý API rút tiền về ngân hàng liên kết
 * Endpoint: POST /api/withdraw
 * 
 * Request Body (JSON):
 * {
 *   "withdraw_amount": 100000,
 *   "bank_id": "VCCB"
 * }
 */
@WebServlet(name = "withdrawServlet", urlPatterns = {"/api/withdraw"})
public class WithdrawServlet extends HttpServlet {
    
    private Validator validator;
    private Gson gson;
    
    @Override
    public void init() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        this.validator = factory.getValidator();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // 1. Parse JSON từ request body
            String requestBody = getRequestBody(request);
            WithdrawRequest withdrawRequest = gson.fromJson(requestBody, WithdrawRequest.class);
            
            // 2. Validate using Jakarta Validation (Auto apply @MultipleOfTenThousand)
            Set<ConstraintViolation<WithdrawRequest>> violations = validator.validate(withdrawRequest);
            
            if (!violations.isEmpty()) {
                // Có lỗi validation
                sendErrorResponse(response, violations);
                return;
            }
            
            // 3. Tất cả validation pass ✅ - Xử lý rút tiền
            processWithdrawal(response, withdrawRequest);
            
        } catch (Exception e) {
            sendInternalErrorResponse(response, e.getMessage());
        }
    }
    
    /**
     * Xử lý rút tiền (Business Logic)
     * - Không cần kiểm tra lại vì tất cả validation đã pass
     */
    private void processWithdrawal(HttpServletResponse response, WithdrawRequest request) throws IOException {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "success");
        result.put("message", "Yêu cầu rút tiền được tiếp nhận thành công");
        result.put("data", new LinkedHashMap<String, Object>() {{
            put("amount", String.format("%,d VNĐ", request.getWithdrawAmount()));
            put("bank_id", request.getBankId());
            put("transaction_id", "TXN-" + System.currentTimeMillis());
            put("status", "pending");
        }});
        
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().print(gson.toJson(result));
    }
    
    /**
     * Gửi error response với chi tiết violation
     */
    private void sendErrorResponse(HttpServletResponse response, 
                                   Set<ConstraintViolation<WithdrawRequest>> violations) throws IOException {
        List<String> errorMessages = violations.stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.toList());
        
        Map<String, Object> errorResponse = new LinkedHashMap<>();
        errorResponse.put("status", "error");
        errorResponse.put("message", "Yêu cầu rút tiền không hợp lệ");
        errorResponse.put("errors", errorMessages);
        
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        response.getWriter().print(gson.toJson(errorResponse));
    }
    
    /**
     * Gửi error response cho lỗi internal server
     */
    private void sendInternalErrorResponse(HttpServletResponse response, String errorDetail) throws IOException {
        Map<String, Object> errorResponse = new LinkedHashMap<>();
        errorResponse.put("status", "error");
        errorResponse.put("message", "Lỗi xử lý yêu cầu");
        errorResponse.put("detail", errorDetail);
        
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.getWriter().print(gson.toJson(errorResponse));
    }
    
    /**
     * Helper: Đọc request body (JSON)
     */
    private String getRequestBody(HttpServletRequest request) throws IOException {
        BufferedReader reader = request.getReader();
        return reader.lines().collect(Collectors.joining());
    }
}

