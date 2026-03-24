package com.luscacodes.banknotificationapi.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Transfer {

    @Id
    @GeneratedValue
    private Long id;

    private Long fromAccountNumber;
    private Long toAccountNumber;

    private BigDecimal amount;

    private LocalDateTime createdAt = LocalDateTime.now();
    
}