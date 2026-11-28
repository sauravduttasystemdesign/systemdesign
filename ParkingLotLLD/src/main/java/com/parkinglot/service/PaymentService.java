package com.parkinglot.service;

import com.parkinglot.model.ParkingTicket;

public interface PaymentService {
    double calculateParkingFee(ParkingTicket parkingTicket);

    boolean processPayment(ParkingTicket parkingTicket, double amount);
}
