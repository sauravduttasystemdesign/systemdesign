package com.paymentprocessor;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public final class PaymentProcessor {
    private final PaymentFactory paymentFactory;

    public void processPayment(String paymentType, double amount) {
        PaymentStrategy ps = paymentFactory.getPaymentStrategy(paymentType);
        ps.pay(amount);
    }
}
