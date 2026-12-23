package entities.vehicle;

import enums.VehicleType;

public class Car extends Vehicle {

    public Car(String vehicleNbr) {
        super(vehicleNbr, VehicleType.CAR);
    }

}
