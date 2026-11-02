package com.paymentprocessor;

import java.util.Objects;

public final class PaymentProcessor {
    private final PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Objects.requireNonNull(paymentStrategy, "paymentStrategy must not be null");
    }

    public void processPayment(double amount) {
        paymentStrategy.pay(amount);
    }
}
