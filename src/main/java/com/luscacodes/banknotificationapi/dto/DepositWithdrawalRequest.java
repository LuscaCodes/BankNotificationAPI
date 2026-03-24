package com.luscacodes.banknotificationapi.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepositWithdrawalRequest {

	@NotNull
    private Long accountNumber;
	
    @NotNull
    @Positive
    private BigDecimal amount;

}