package com.parkinglot.service;

import java.util.Map;

import com.parkinglot.enums.ParkingSpotEnum;

public interface DisplayService {
    void updateAvailability(Map<ParkingSpotEnum, Integer> availableSpotCounts);
}
