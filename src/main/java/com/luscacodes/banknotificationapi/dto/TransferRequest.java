package com.luscacodes.banknotificationapi.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {

	@NotNull
    private Long from;
	
	@NotNull
    private Long to;
	
	@NotNull
	@Positive
    private BigDecimal amount;
    
}