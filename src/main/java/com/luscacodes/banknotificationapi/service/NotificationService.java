package com.luscacodes.banknotificationapi.service;

import java.math.BigDecimal;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Async
    public void notifyTransfer(Long from, Long to, BigDecimal amount) {
        System.out.println("Transfered " + amount + " from " + from + " to " + to);
    }
}