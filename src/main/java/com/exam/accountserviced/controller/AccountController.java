package com.exam.accountserviced.controller;

import com.exam.accountserviced.dto.AccountRequest;
import com.exam.accountserviced.dto.AccountResponse;
import com.exam.accountserviced.dto.CustomerResponse;
import com.exam.accountserviced.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<?> createAccount(@Validated @RequestBody AccountRequest request) {
        try {
            AccountResponse response = accountService.createAccount(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new AccountResponse(null, 400, e.getMessage()),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<?> getCustomer(@PathVariable String customerNumber) {
        try {
            CustomerResponse response = accountService.getCustomerInfo(customerNumber);
            return ResponseEntity.status(HttpStatus.FOUND).body(response);
        } catch (RuntimeException ex) {
            Map<String, Object> response = new HashMap<>();
            response.put("transactionStatusCode", 401);
            response.put("transactionStatusDescription", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}
