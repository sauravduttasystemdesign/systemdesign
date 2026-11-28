package com.parkinglot.model;

public class Compact extends ParkingSpot {
    public Compact() {}

    public Compact(Long id, int floorNo, double amount, boolean isFree) {
        super(id, floorNo, amount, isFree);
    }

    @Override
    public double costOfParking() {
        return getAmount();
    }
}
