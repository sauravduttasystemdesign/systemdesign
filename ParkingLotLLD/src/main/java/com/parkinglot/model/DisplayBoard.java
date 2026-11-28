package com.parkinglot.model;

import java.util.Map;

import com.parkinglot.enums.ParkingSpotEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DisplayBoard {
    private String name;
    private Map<ParkingSpotEnum, Integer> freeParkingSpots;
}
