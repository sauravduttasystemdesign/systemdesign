package com.paymentprocessor;

public final class NetbankingPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Netbanking");
    }
}
