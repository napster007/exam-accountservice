package com.exam.accountserviced.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CustomerResponse {
    private String customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<AccountInfo> savings;
    private int transactionStatusCode;
    private String transactionStatusDescription;

    @Data
    @AllArgsConstructor
    public static class AccountInfo {
        private Long accountNumber;
        private String accountType;
        private double availableBalance;
    }
}
