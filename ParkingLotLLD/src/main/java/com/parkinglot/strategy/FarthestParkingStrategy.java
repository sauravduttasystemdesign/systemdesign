package com.parkinglot.strategy;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import com.parkinglot.model.ParkingSpot;

public final class FarthestParkingStrategy implements ParkingStrategy {
    private static final Comparator<ParkingSpot> BY_FLOOR_THEN_ID =
            Comparator.comparingInt(ParkingSpot::getFloorNo)
                    .thenComparing(ParkingSpot::getId);

    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingSpot> spots) {
        return Objects.requireNonNull(spots, "spots must not be null").stream()
                .filter(Objects::nonNull)
                .filter(ParkingSpot::isFree)
                .max(BY_FLOOR_THEN_ID);
    }
}
