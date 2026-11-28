package com.parkinglot.strategy;

import java.util.List;
import java.util.Optional;

import com.parkinglot.model.ParkingSpot;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingSpot> spots);
}
