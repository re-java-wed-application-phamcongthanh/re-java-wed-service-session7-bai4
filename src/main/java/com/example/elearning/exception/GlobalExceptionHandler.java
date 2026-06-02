package com.example.elearning.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Công cụ làm HTTP Response: Chặn ngoại lệ trồi lên từ Controller và format lại thành JSON
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", 404);
        errorResponse.put("message", ex.getMessage());
        
        // Trả về JSON chuẩn, KHÔNG lộ StackTrace
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
