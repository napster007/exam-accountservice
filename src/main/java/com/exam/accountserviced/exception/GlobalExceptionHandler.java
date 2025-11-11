package com.exam.accountserviced.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        // Extract the first validation error message (you can loop if you want multiple)
        FieldError fieldError = ex.getBindingResult().getFieldError();

        String message = "Validation failed";
        if (fieldError != null) {
            message = fieldError.getDefaultMessage();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("transactionStatusCode", HttpStatus.BAD_REQUEST.value());
        response.put("transactionStatusDescription", message);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Optional: handle other exceptions (like customer not found)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntime(RuntimeException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("transactionStatusCode", HttpStatus.BAD_REQUEST.value());
        response.put("transactionStatusDescription", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
