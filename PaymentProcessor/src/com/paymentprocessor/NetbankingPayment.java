package com.paymentprocessor;

import org.springframework.stereotype.Component;

@Component("NET_BANKING")
public final class NetbankingPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Netbanking");
    }
}
