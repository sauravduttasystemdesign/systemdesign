package com.parkinglot.service;

import com.parkinglot.model.ParkingTicket;
import com.parkinglot.enums.PaymentType;

public interface PaymentService {
    boolean processPayment(ParkingTicket parkingTicket, double amount, PaymentType paymentType);
}
