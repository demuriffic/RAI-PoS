package com.example.raipos.service.payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    void process(BigDecimal amount);
}