package com.luscacodes.banknotificationapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luscacodes.banknotificationapi.dto.AccountResponse;
import com.luscacodes.banknotificationapi.dto.CreateAccountRequest;
import com.luscacodes.banknotificationapi.dto.DepositWithdrawalRequest;
import com.luscacodes.banknotificationapi.exception.BusinessException;
import com.luscacodes.banknotificationapi.model.Account;
import com.luscacodes.banknotificationapi.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }
    
    public List<AccountResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(account -> toResponse(account))
                .toList();
    }

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {
        Account account = new Account();
        account.setAccountNumber(repository.getNextAccountNumber());
        account.setName(request.getName());
        account.setBalance(request.getInitialBalance());

        repository.save(account);
        
        return toResponse(account);
    }

    @Transactional
    public AccountResponse deposit(DepositWithdrawalRequest request) {
        Account account = repository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new BusinessException("Account not found"));

        account.setBalance(account.getBalance().add(request.getAmount()));

        repository.save(account);
        
        return toResponse(account);
    }
    @Transactional
    public AccountResponse withdrawal(DepositWithdrawalRequest request) {
        Account account = repository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new BusinessException("Account not found"));

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BusinessException("Insufficient funds");
        }

        account.setBalance(account.getBalance().subtract(request.getAmount()));

        repository.save(account);
        
        return toResponse(account);
    }
    
    public AccountResponse getByAccountNumber(Long accountNumber) {
        Account account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new BusinessException("Account not found"));

        return toResponse(account);
    }
    
    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getAccountNumber(),
                account.getName(),
                account.getBalance()
        );
    }
    
}