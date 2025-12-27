package com.example.raipos.service.payment;

import com.example.raipos.model.PaymentMethod;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentStrategyFactory {

    private final CashPaymentStrategy cashStrategy;
    private final CreditCardPaymentStrategy cardStrategy;

    public PaymentStrategy getStrategy(PaymentMethod method) {
        return switch (method) {
            case CASH -> cashStrategy;
            case CREDIT_CARD -> cardStrategy;
            case DIGITAL_WALLET -> throw new UnsupportedOperationException("Digital Wallet not implemented yet");
        };
    }
}