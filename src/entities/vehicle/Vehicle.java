package entities.vehicle;

import enums.VehicleType;

public abstract class Vehicle {

    final String vehicleNbr; // lot other details can be there related to driver information
    final VehicleType type;

    protected Vehicle(String vehicleNbr, VehicleType type) {
        this.vehicleNbr = vehicleNbr;
        this.type = type;
    }

    public String getVehicleNbr() {
        return vehicleNbr;
    }

    public VehicleType getType() {
        return type;
    }
}
