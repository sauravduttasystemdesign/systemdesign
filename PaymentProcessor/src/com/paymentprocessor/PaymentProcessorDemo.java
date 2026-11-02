package com.paymentprocessor;

import java.util.Map;

public final class PaymentProcessorDemo {
    private PaymentProcessorDemo() {}

    public static void main(String[] args) {
        Map<String, PaymentStrategy> strategies = Map.of(
                "UPI", new UpiPayment(),
                "CREDIT_CARD", new CreditCardPayment(),
                "NET_BANKING", new NetbankingPayment());

        PaymentFactory paymentFactory = new PaymentFactory(strategies);
        PaymentProcessor paymentProcessor = new PaymentProcessor(paymentFactory);

        paymentProcessor.processPayment("UPI", 499.00);
        paymentProcessor.processPayment("CREDIT_CARD", 1299.50);
        paymentProcessor.processPayment("NET_BANKING", 2500.00);
    }
}
