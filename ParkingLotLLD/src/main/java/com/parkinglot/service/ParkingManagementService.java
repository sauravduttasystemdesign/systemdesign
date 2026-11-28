package com.parkinglot.service;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.model.ParkingTicket;

public interface ParkingManagementService {
    ParkingTicket parkVehicle(Long vehicleId, ParkingSpotEnum requestedSpotType);

    void unparkVehicle(ParkingTicket parkingTicket);
}
