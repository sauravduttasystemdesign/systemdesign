package com.parkinglot.service;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.enums.PaymentType;
import com.parkinglot.model.ParkingTicket;

public interface ParkingManagementService {
    ParkingTicket parkVehicle(Long vehicleId, ParkingSpotEnum requestedSpotType);

    void unparkVehicle(ParkingTicket parkingTicket, PaymentType paymentType);
}
