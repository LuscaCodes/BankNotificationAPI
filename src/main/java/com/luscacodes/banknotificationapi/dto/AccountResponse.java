package com.luscacodes.banknotificationapi.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AccountResponse {
	
    private Long accountNumber;

    private String name;

    private BigDecimal balance;
    
}
