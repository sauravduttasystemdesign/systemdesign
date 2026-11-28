package com.parkinglot.enums;

import com.parkinglot.model.Compact;
import com.parkinglot.model.Large;
import com.parkinglot.model.Mini;

public enum ParkingSpotEnum {
    COMPACT(Compact.class),
    MINI(Mini.class),
    LARGE(Large.class);

    private final Class parkingSpot;

    ParkingSpotEnum(Class parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Class getParkingSpot() {
        return parkingSpot;
    }
}
