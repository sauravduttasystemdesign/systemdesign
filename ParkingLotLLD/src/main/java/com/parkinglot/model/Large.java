package com.parkinglot.model;

public class Large extends ParkingSpot {
    public Large() {}

    public Large(Long id, int floorNo, double amount, boolean isFree) {
        super(id, floorNo, amount, isFree);
    }

    @Override
    public double costOfParking() {
        return getAmount();
    }
}
