package com.luscacodes.banknotificationapi.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {

	@NotBlank
    private String name;
	
    @NotNull
    @PositiveOrZero
    private BigDecimal initialBalance;

}