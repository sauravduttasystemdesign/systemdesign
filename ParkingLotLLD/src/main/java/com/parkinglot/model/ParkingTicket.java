package com.parkinglot.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingTicket {
    private Long id;
    private Long vehicleId;
    private ParkingSpot parkingSpot;
    private LocalDateTime timeCheckedIn;
}
