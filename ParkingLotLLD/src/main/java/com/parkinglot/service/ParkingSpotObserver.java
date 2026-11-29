package com.parkinglot.service;

import java.util.Map;

import com.parkinglot.enums.ParkingSpotEnum;

public interface ParkingSpotObserver {
    void onAvailabilityChanged(Map<ParkingSpotEnum, Integer> availableSpotCounts);
}
