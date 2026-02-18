package org.monks.models;

import lombok.Getter;

@Getter
public class Vehicle {
    private final String id;
    private final VehicleType type;
    private final String licensePlate;

    public Vehicle(String id, VehicleType type, String licensePlate) {
        this.id = id;
        this.type = type;
        this.licensePlate = licensePlate;
    }
}
