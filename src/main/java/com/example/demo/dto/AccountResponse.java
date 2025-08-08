package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {
    private long customerNumber ;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}
