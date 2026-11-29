package com.parkinglot.service;

import com.parkinglot.model.ParkingTicket;

/** Strategy contract for a payment channel. */
public interface PaymentMethod {
    boolean pay(ParkingTicket parkingTicket, double amount);
}
