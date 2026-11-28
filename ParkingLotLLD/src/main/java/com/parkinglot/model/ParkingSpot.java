package com.parkinglot.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class ParkingSpot {
    private Long id;
    private int floorNo;
    private double amount;
    private boolean isFree;

    protected ParkingSpot() {}

    protected ParkingSpot(Long id, int floorNo, double amount, boolean isFree) {
        this.id = id;
        this.floorNo = floorNo;
        this.amount = amount;
        this.isFree = isFree;
    }

    public abstract double costOfParking();
}
