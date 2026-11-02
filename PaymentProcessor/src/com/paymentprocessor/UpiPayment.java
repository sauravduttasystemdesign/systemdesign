package com.paymentprocessor;

import org.springframework.stereotype.Component;

@Component("UPI")
public final class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}
