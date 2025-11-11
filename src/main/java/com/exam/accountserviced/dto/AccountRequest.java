package com.exam.accountserviced.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {

    @NotBlank(message = "Customer name is required field")
    private String customerName;

    @NotBlank(message = "Customer mobile is required field")
    private String customerMobile;

    @NotBlank(message = "Email is required field")
    @Email(message = "Email format is invalid")
    private String customerEmail;

    @NotBlank(message = "Address1 is required field")
    private String address1;

    private String address2;

    @NotNull(message = "Account type is required field (S or C)")
    private String accountType;
}
