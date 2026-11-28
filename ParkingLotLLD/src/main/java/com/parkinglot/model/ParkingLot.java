package com.parkinglot.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingLot {
    private String name;
    private List<Entrance> entry;
    private List<Exit> exit;
    private DisplayBoard displayBoard;
    List<ParkingSpot> parkingSpot;
}
