package com.example.demo.service;

import com.example.demo.dto.AccountDetailsResponse;
import com.example.demo.dto.AccountRequest;
import com.example.demo.dto.AccountResponse;

public interface AccountService {
    AccountResponse createAccount(AccountRequest request);
    AccountDetailsResponse getAccountDetailsById(Long customerID);
}
