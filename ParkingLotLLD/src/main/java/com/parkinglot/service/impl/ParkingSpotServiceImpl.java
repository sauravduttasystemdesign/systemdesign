package com.parkinglot.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import com.parkinglot.enums.ParkingSpotEnum;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.service.ParkingSpotObserver;
import com.parkinglot.service.ParkingSpotService;
import com.parkinglot.strategy.ParkingStrategy;

public final class ParkingSpotServiceImpl implements ParkingSpotService {
    private final List<ParkingSpot> spots;
    private final CopyOnWriteArrayList<ParkingSpotObserver> observers = new CopyOnWriteArrayList<>();

    public ParkingSpotServiceImpl(List<ParkingSpot> spots) {
        this.spots = new ArrayList<>(Objects.requireNonNull(spots, "spots must not be null"));
    }

    @Override
    public ParkingSpot findAvailableSpot(ParkingSpotEnum spotType, ParkingStrategy parkingStrategy) {
        Objects.requireNonNull(spotType, "spotType must not be null");
        Objects.requireNonNull(parkingStrategy, "parkingStrategy must not be null");

        List<ParkingSpot> compatibleSpots;
        synchronized (this) {
            compatibleSpots = spots.stream()
                    .filter(Objects::nonNull)
                    .filter(spotType.getParkingSpot()::isInstance)
                    .collect(Collectors.toList());
        }

        return parkingStrategy.findSpot(compatibleSpots)
                .orElseThrow(() -> new IllegalStateException("No free " + spotType + " parking spot is available"));
    }

    @Override
    public void markOccupied(ParkingSpot parkingSpot) {
        Map<ParkingSpotEnum, Integer> counts;
        synchronized (this) {
            requireManagedSpot(parkingSpot);
            if (!parkingSpot.isFree()) {
                throw new IllegalStateException("Parking spot is already occupied");
            }
            parkingSpot.setFree(false);
            counts = getAvailableSpotCounts();
        }
        notifyObservers(counts);
    }

    @Override
    public void releaseSpot(ParkingSpot parkingSpot) {
        Map<ParkingSpotEnum, Integer> counts;
        synchronized (this) {
            requireManagedSpot(parkingSpot);
            if (parkingSpot.isFree()) {
                throw new IllegalStateException("Parking spot is already free");
            }
            parkingSpot.setFree(true);
            counts = getAvailableSpotCounts();
        }
        notifyObservers(counts);
    }

    @Override
    public synchronized Map<ParkingSpotEnum, Integer> getAvailableSpotCounts() {
        Map<ParkingSpotEnum, Integer> counts = new EnumMap<>(ParkingSpotEnum.class);
        for (ParkingSpotEnum type : ParkingSpotEnum.values()) {
            counts.put(type, 0);
        }
        for (ParkingSpot spot : spots) {
            if (spot != null && spot.isFree()) {
                ParkingSpotEnum type = getTypeFor(spot);
                counts.put(type, counts.get(type) + 1);
            }
        }
        return Collections.unmodifiableMap(counts);
    }

    @Override
    public void registerObserver(ParkingSpotObserver observer) {
        ParkingSpotObserver nonNullObserver = Objects.requireNonNull(observer, "observer must not be null");
        if (observers.addIfAbsent(nonNullObserver)) {
            notifyObservers(getAvailableSpotCounts());
        }
    }

    @Override
    public void unregisterObserver(ParkingSpotObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(Map<ParkingSpotEnum, Integer> counts) {
        for (ParkingSpotObserver observer : observers) {
            try {
                observer.onAvailabilityChanged(counts);
            } catch (RuntimeException observerFailure) {
                System.err.println("Availability observer failed: " + observerFailure.getMessage());
            }
        }
    }

    private void requireManagedSpot(ParkingSpot parkingSpot) {
        Objects.requireNonNull(parkingSpot, "parkingSpot must not be null");
        if (!spots.contains(parkingSpot)) {
            throw new IllegalArgumentException("Parking spot does not belong to this parking lot");
        }
    }

    private ParkingSpotEnum getTypeFor(ParkingSpot parkingSpot) {
        for (ParkingSpotEnum type : ParkingSpotEnum.values()) {
            if (type.getParkingSpot().isInstance(parkingSpot)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unsupported parking spot class: " + parkingSpot.getClass().getName());
    }
}
