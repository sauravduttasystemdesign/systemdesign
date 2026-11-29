package com.parkinglot.enums;

import com.parkinglot.model.Compact;
import com.parkinglot.model.Large;
import com.parkinglot.model.Mini;
import com.parkinglot.model.ParkingSpot;

public enum ParkingSpotEnum {
    COMPACT(Compact.class),
    MINI(Mini.class),
    LARGE(Large.class);

    private final Class<? extends ParkingSpot> parkingSpot;

    ParkingSpotEnum(Class<? extends ParkingSpot> parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Class<? extends ParkingSpot> getParkingSpot() {
        return parkingSpot;
    }
}
