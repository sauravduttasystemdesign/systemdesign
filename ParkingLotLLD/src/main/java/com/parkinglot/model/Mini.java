package com.parkinglot.model;

public class Mini extends ParkingSpot {
    public Mini() {}

    public Mini(Long id, int floorNo, double amount, boolean isFree) {
        super(id, floorNo, amount, isFree);
    }

    @Override
    public double costOfParking() {
        return getAmount();
    }
}
