package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SavingDTO {
    private Long accountNumber;
    private String accountType;
    private double availableBalance;
}
