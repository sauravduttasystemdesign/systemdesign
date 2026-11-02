package com.paymentprocessor;

import org.springframework.stereotype.Component;

@Component("CREDIT_CARD")
public final class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
