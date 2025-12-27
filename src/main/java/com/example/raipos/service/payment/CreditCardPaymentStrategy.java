package com.example.raipos.service.payment;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void process(BigDecimal amount) {
        // Add your Stripe/Paypal API here
        System.out.println("LOG: Connecting to Bank... Processing CARD payment of: $" + amount);
    }
}