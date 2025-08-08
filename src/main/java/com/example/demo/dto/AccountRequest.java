package com.example.demo.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.example.demo.entity.AccountType;

import lombok.Data;

@Data
public class AccountRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;
    @NotBlank(message = "Customer mobile number is required")
    private String customerMobile;
    @NotBlank(message = "Email is required field")
    @Email(message = "Invalid Email format")
    private String customerEmail;
    @NotBlank(message = "Address is required")
    private String address1;
    private String address2;

    @NotNull(message = "Account Type is required")
    private AccountType accountType;


}
