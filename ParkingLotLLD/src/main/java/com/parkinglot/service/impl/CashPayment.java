package com.parkinglot.service.impl;

import java.util.Objects;

import com.parkinglot.model.ParkingTicket;
import com.parkinglot.service.PaymentMethod;

public final class CashPayment implements PaymentMethod {
    @Override
    public boolean pay(ParkingTicket parkingTicket, double amount) {
        Objects.requireNonNull(parkingTicket, "parkingTicket must not be null");
        System.out.println("Cash payment received for ticket " + parkingTicket.getId() + ": " + amount);
        return true;
    }
}
