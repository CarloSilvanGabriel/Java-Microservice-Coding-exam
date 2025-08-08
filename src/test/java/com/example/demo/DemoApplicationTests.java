package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.springframework.http.MediaType;

import com.example.demo.entity.Account;
import com.example.demo.entity.AccountType;
import com.example.demo.repository.AccountRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

	@Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AccountRepository accountRepository;

    @BeforeEach
    void setup() {
        accountRepository.deleteAll(); // clean DB before each test
    }

    @Test
    void testCreateAccount_Success() throws Exception {
        Account account = Account.builder()
                .customerName("Test User")
                .customerMobile("09081234567")
                .customerEmail("test12345@gmail.com")
                .address1("test address")
                .address2("test address 2")
                .accountType(AccountType.S)
                .build();

        mockMvc.perform(post("/api/v1/account")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(account)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer is created"));
    }

	@Test
    void testCreateAccount_Failed() throws Exception {
        Account account = Account.builder()
                .customerName("Test User")
                .customerMobile("09081234567")
                .customerEmail("")
                .address1("test address")
                .address2("test address 2")
                .accountType(AccountType.S)
                .build();

        mockMvc.perform(post("/api/v1/account")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(account)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Email is required field"));
    }

   
    @Test
    void testGetAccount_Success() throws Exception {
        // Save test account in DB first
        Account account = Account.builder()
                .customerNumber(1L)
                .customerName("Test User")
                .customerMobile("09081234567")
                .customerEmail("test12345@gmail.com")
                .address1("test address")
                .address2("test address 2")
                .accountType(AccountType.S)
                .build();
        accountRepository.save(account);

        mockMvc.perform(get("/api/v1/account/{customerNumber}", 1L))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.transactionStatusCode").value(302))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer account found"))
                .andExpect(jsonPath("$.customerNumber").value(1L));
    }

    @Test
    void testGetAccount_NotFound() throws Exception {
        mockMvc.perform(get("/api/v1/account/{customerNumber}", 99999999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.transactionStatusCode").value(401))
                .andExpect(jsonPath("$.transactionStatusDescription").value("Customer not found"));
    }

}
