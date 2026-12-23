package entities.vehicle;

import enums.VehicleType;

public class Truck extends Vehicle {

    public Truck(String vehicleNbr) {
        super(vehicleNbr, VehicleType.TRUCK);
    }

}
