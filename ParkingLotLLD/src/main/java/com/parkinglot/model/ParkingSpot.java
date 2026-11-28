package com.parkinglot.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class ParkingSpot {
    private Long id;
    private int floorNo;
    private double amount;
    private boolean isFree;

    public abstract double costOfParking();
}
