package com.parkinglot.service.impl;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

import com.parkinglot.model.ParkingTicket;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.service.PaymentService;

public final class PaymentServiceImpl implements PaymentService {
    @Override
    public double calculateParkingFee(ParkingTicket parkingTicket) {
        Objects.requireNonNull(parkingTicket, "parkingTicket must not be null");
        ParkingSpot spot = Objects.requireNonNull(parkingTicket.getParkingSpot(), "ticket must have a parking spot");
        LocalDateTime checkedIn = Objects.requireNonNull(parkingTicket.getTimeCheckedIn(), "ticket must have a check-in time");
        long minutes = Duration.between(checkedIn, LocalDateTime.now()).toMinutes();
        if (minutes < 0) {
            throw new IllegalArgumentException("Ticket check-in time cannot be in the future");
        }
        long billedHours = Math.max(1, (minutes + 59) / 60);
        return spot.costOfParking() * billedHours;
    }

    @Override
    public boolean processPayment(ParkingTicket parkingTicket, double amount) {
        Objects.requireNonNull(parkingTicket, "parkingTicket must not be null");
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Payment amount must be a finite non-negative value");
        }
        System.out.println("Payment received for ticket " + parkingTicket.getId() + ": " + amount);
        return true;
    }
}
