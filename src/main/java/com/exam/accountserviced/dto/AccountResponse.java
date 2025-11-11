package com.exam.accountserviced.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountResponse {
    private String customerNumber;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}
