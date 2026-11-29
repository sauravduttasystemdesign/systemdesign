package com.parkinglot.service.impl;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.enums.PaymentType;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.service.ParkingManagementService;
import com.parkinglot.service.ParkingSpotService;
import com.parkinglot.service.PaymentService;
import com.parkinglot.strategy.ParkingStrategy;

public final class ParkingManagementServiceImpl implements ParkingManagementService {
    private final ParkingSpotService parkingSpotService;
    private final PaymentService paymentService;
    private final ParkingStrategy parkingStrategy;
    private final AtomicLong nextTicketId = new AtomicLong(1);

    public ParkingManagementServiceImpl(
            ParkingSpotService parkingSpotService,
            PaymentService paymentService,
            ParkingStrategy parkingStrategy) {
        this.parkingSpotService = Objects.requireNonNull(parkingSpotService, "parkingSpotService must not be null");
        this.paymentService = Objects.requireNonNull(paymentService, "paymentService must not be null");
        this.parkingStrategy = Objects.requireNonNull(parkingStrategy, "parkingStrategy must not be null");
    }

    @Override
    public ParkingTicket parkVehicle(Long vehicleId, ParkingSpotEnum requestedSpotType) {
        Objects.requireNonNull(vehicleId, "vehicleId must not be null");
        ParkingSpot spot = parkingSpotService.findAvailableSpot(requestedSpotType, parkingStrategy);
        parkingSpotService.markOccupied(spot);

        ParkingTicket ticket = new ParkingTicket();
        ticket.setId(nextTicketId.getAndIncrement());
        ticket.setVehicleId(vehicleId);
        ticket.setParkingSpot(spot);
        ticket.setTimeCheckedIn(LocalDateTime.now());
        return ticket;
    }

    @Override
    public void unparkVehicle(ParkingTicket parkingTicket, PaymentType paymentType) {
        Objects.requireNonNull(parkingTicket, "parkingTicket must not be null");
        double amount = calculateParkingFee(parkingTicket);
        if (!paymentService.processPayment(parkingTicket, amount, paymentType)) {
            throw new IllegalStateException("Payment failed; parking spot remains occupied");
        }
        parkingSpotService.releaseSpot(parkingTicket.getParkingSpot());
    }

    private double calculateParkingFee(ParkingTicket parkingTicket) {
        ParkingSpot spot = Objects.requireNonNull(
                parkingTicket.getParkingSpot(), "ticket must have a parking spot");
        LocalDateTime checkedIn = Objects.requireNonNull(
                parkingTicket.getTimeCheckedIn(), "ticket must have a check-in time");
        long minutes = Duration.between(checkedIn, LocalDateTime.now()).toMinutes();
        if (minutes < 0) {
            throw new IllegalArgumentException("Ticket check-in time cannot be in the future");
        }
        long billedHours = Math.max(1, (minutes + 59) / 60);
        return spot.costOfParking() * billedHours;
    }
}
