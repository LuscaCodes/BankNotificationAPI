package com.luscacodes.banknotificationapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.luscacodes.banknotificationapi.dto.AccountResponse;
import com.luscacodes.banknotificationapi.dto.CreateAccountRequest;
import com.luscacodes.banknotificationapi.dto.DepositWithdrawalRequest;
import com.luscacodes.banknotificationapi.exception.BusinessException;
import com.luscacodes.banknotificationapi.model.Account;
import com.luscacodes.banknotificationapi.model.Transfer;
import com.luscacodes.banknotificationapi.repository.AccountRepository;
import com.luscacodes.banknotificationapi.repository.TransferRepository;
import com.luscacodes.banknotificationapi.service.AccountService;
import com.luscacodes.banknotificationapi.service.NotificationService;
import com.luscacodes.banknotificationapi.service.TransferService;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class BankNotificationApiApplicationTests {

	@Mock
    private AccountRepository accountRepository;

    @Mock
    private NotificationService notificationService;
    
	@Mock
    private TransferRepository transferRepository;
	

    @InjectMocks
    private AccountService accountService;
    
    @InjectMocks
    private TransferService transferService;
    
	@Test
	void shouldCreateAccount() {
	    CreateAccountRequest request = new CreateAccountRequest();
	    request.setName("João");
	    request.setInitialBalance(BigDecimal.valueOf(100));

	    when(accountRepository.getNextAccountNumber()).thenReturn(1001L);

	    AccountResponse response = accountService.createAccount(request);

	    assertEquals(1001L, response.getAccountNumber());
	    assertEquals("Lucas", response.getName());
	    assertEquals(BigDecimal.valueOf(100), response.getBalance());

	    verify(accountRepository).save(any(Account.class));
	}
	
	@Test
	void shouldDeposit() {
	    Account account = new Account();
	    account.setAccountNumber(1L);
	    account.setBalance(BigDecimal.valueOf(100));

	    when(accountRepository.findByAccountNumber(1L))
	            .thenReturn(Optional.of(account));

	    DepositWithdrawalRequest request = new DepositWithdrawalRequest();
	    request.setAccountNumber(1L);
	    request.setAmount(BigDecimal.valueOf(50));

	    AccountResponse response = accountService.deposit(request);

	    assertEquals(BigDecimal.valueOf(150), response.getBalance());
	}
	
	@Test
	void shouldThrowWhenInsufficientFunds() {
	    Account account = new Account();
	    account.setBalance(BigDecimal.valueOf(50));

	    when(accountRepository.findByAccountNumber(1L))
	            .thenReturn(Optional.of(account));

	    DepositWithdrawalRequest request = new DepositWithdrawalRequest();
	    request.setAccountNumber(1L);
	    request.setAmount(BigDecimal.valueOf(100));

	    assertThrows(BusinessException.class,
	            () -> accountService.withdrawal(request));
	}
	
	@Test
	void shouldTransfer() {
	    Account from = new Account();
	    from.setAccountNumber(1L);
	    from.setBalance(BigDecimal.valueOf(200));

	    Account to = new Account();
	    to.setAccountNumber(2L);
	    to.setBalance(BigDecimal.valueOf(100));

	    when(accountRepository.findByAccountNumber(1L))
	            .thenReturn(Optional.of(from));
	    when(accountRepository.findByAccountNumber(2L))
	            .thenReturn(Optional.of(to));

	    transferService.transfer(1L, 2L, BigDecimal.valueOf(50));

	    assertEquals(BigDecimal.valueOf(150), from.getBalance());
	    assertEquals(BigDecimal.valueOf(150), to.getBalance());

	    verify(transferRepository).save(any(Transfer.class));
	}
	
	@Test
	void shouldFailSameAccount() {
	    assertThrows(BusinessException.class,
	            () -> transferService.transfer(1L, 1L, BigDecimal.TEN));
	}
	
}
