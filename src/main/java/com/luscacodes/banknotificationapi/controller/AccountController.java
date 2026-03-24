package com.luscacodes.banknotificationapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luscacodes.banknotificationapi.dto.AccountResponse;
import com.luscacodes.banknotificationapi.dto.CreateAccountRequest;
import com.luscacodes.banknotificationapi.dto.DepositWithdrawalRequest;
import com.luscacodes.banknotificationapi.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    
    @PostMapping("/create")
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
        AccountResponse account = service.createAccount(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }
    
    
    @PostMapping("/deposit")
    public ResponseEntity<AccountResponse> deposit(@Valid @RequestBody DepositWithdrawalRequest request) {
    	AccountResponse account = service.deposit(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }
    
    @PostMapping("/withdrawal")
    public ResponseEntity<AccountResponse> withdrawal(@Valid @RequestBody DepositWithdrawalRequest request) {
    	AccountResponse account = service.withdrawal(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }
    
}