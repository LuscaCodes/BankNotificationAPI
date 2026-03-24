package com.luscacodes.banknotificationapi.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.luscacodes.banknotificationapi.exception.BusinessException;
import com.luscacodes.banknotificationapi.model.Account;
import com.luscacodes.banknotificationapi.model.Transfer;
import com.luscacodes.banknotificationapi.repository.AccountRepository;
import com.luscacodes.banknotificationapi.repository.TransferRepository;

import jakarta.transaction.Transactional;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;
    private final NotificationService notificationService;

    public TransferService(AccountRepository accountRepository,
                           TransferRepository transferRepository,
                           NotificationService notificationService) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public void transfer(Long fromAccount, Long toAccount, BigDecimal amount) {
        if (fromAccount.equals(toAccount)) {
            throw new BusinessException("Accounts can't be the same");
        }

        Account from = accountRepository.findByAccountNumber(fromAccount)
                .orElseThrow(() -> new BusinessException("Origin account not found"));

        Account to = accountRepository.findByAccountNumber(toAccount)
                .orElseThrow(() -> new BusinessException("Target account not found"));

        if (from.getBalance().compareTo(amount) < 0) {
            throw new BusinessException("Insufficient funds");
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        accountRepository.save(from);
        accountRepository.save(to);

        Transfer tx = new Transfer();
        tx.setFromAccountNumber(fromAccount);
        tx.setToAccountNumber(toAccount);
        tx.setAmount(amount);

        transferRepository.save(tx);

        notificationService.notifyTransfer(fromAccount, toAccount, amount);
    }
}