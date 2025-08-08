package com.example.demo.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountDetailsResponse {
    private Long customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<SavingDTO> savings;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}
