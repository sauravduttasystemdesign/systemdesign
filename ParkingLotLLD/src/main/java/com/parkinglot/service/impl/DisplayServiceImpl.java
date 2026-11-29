package com.parkinglot.service.impl;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.model.DisplayBoard;
import com.parkinglot.service.DisplayService;

public final class DisplayServiceImpl implements DisplayService {
    private final DisplayBoard displayBoard;

    public DisplayServiceImpl(DisplayBoard displayBoard) {
        this.displayBoard = Objects.requireNonNull(displayBoard, "displayBoard must not be null");
    }

    @Override
    public void onAvailabilityChanged(Map<ParkingSpotEnum, Integer> availableSpotCounts) {
        updateAvailability(availableSpotCounts);
    }

    @Override
    public void updateAvailability(Map<ParkingSpotEnum, Integer> availableSpotCounts) {
        Objects.requireNonNull(availableSpotCounts, "availableSpotCounts must not be null");
        Map<ParkingSpotEnum, Integer> snapshot = new EnumMap<>(ParkingSpotEnum.class);
        snapshot.putAll(availableSpotCounts);
        displayBoard.setFreeParkingSpots(Collections.unmodifiableMap(snapshot));
        System.out.println(displayBoard.getName() + " availability: " + displayBoard.getFreeParkingSpots());
    }
}
