package com.parkinglot.service;

import java.util.Map;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.strategy.ParkingStrategy;

public interface ParkingSpotService {
    ParkingSpot findAvailableSpot(ParkingSpotEnum spotType, ParkingStrategy parkingStrategy);

    void markOccupied(ParkingSpot parkingSpot);

    void releaseSpot(ParkingSpot parkingSpot);

    Map<ParkingSpotEnum, Integer> getAvailableSpotCounts();

    void registerObserver(ParkingSpotObserver observer);

    void unregisterObserver(ParkingSpotObserver observer);
}
