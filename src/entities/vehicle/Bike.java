package entities.vehicle;

import enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(String vehicleNbr) {
        super(vehicleNbr, VehicleType.BIKE);
    }

}
