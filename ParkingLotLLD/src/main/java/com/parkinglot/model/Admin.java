package com.parkinglot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Admin {
    private Long id;
    private String name;
    private String email;
    private String password;
    private ParkingLot parkingLot;
}
