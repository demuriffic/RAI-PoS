package com.example.raipos.service.payment;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public void process(BigDecimal amount) {
        System.out.println("Processing CASH payment of: $" + amount);
    }
}