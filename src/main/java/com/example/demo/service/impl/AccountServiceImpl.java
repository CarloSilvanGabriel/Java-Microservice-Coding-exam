package com.example.demo.service.impl;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AccountDetailsResponse;
import com.example.demo.dto.AccountRequest;
import com.example.demo.dto.AccountResponse;
import com.example.demo.dto.SavingDTO;
import com.example.demo.entity.Account;
import com.example.demo.exception.CustomerNotFoundException;
import com.example.demo.repository.AccountRepository;
import com.example.demo.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository accountRepository;

    @Override
    public AccountResponse createAccount(AccountRequest request) {
        Account account = Account.builder()
                                .customerName(request.getCustomerName())
                                .customerEmail(request.getCustomerEmail())
                                .customerMobile(request.getCustomerMobile())
                                .address1(request.getAddress1())
                                .address2(request.getAddress2())
                                .accountType(request.getAccountType())
                                .build();
        Account saved = accountRepository.save(account);

        return AccountResponse.builder()
                            .customerNumber(saved.getCustomerNumber())
                            .transactionStatusCode(201)
                            .transactionStatusDescription("Customer is created")
                            .build();
        
    }


    @Override
    public AccountDetailsResponse getAccountDetailsById(Long customerID){
        Account account = accountRepository.findById(customerID)
                    .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
        SavingDTO saving = SavingDTO.builder()
                        .accountNumber(10001L)
                        .availableBalance(500)
                        .accountType(account.getAccountType().name().equals("S") ? "Savings" : "Checking")
                        .build();
        return AccountDetailsResponse.builder()
                .customerNumber(account.getCustomerNumber())
                .customerEmail(account.getCustomerEmail())
                .customerMobile(account.getCustomerMobile())
                .customerName(account.getCustomerName())
                .address1(account.getAddress1())
                .address2(account.getAddress2())
                .savings(Collections.singletonList(saving))
                .transactionStatusCode(HttpStatus.FOUND.value())
                .transactionStatusDescription("Customer account found")
                .build();
    }
    
}
