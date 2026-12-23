package factories;
import entities.vehicle.Bike;
import entities.vehicle.Car;
import entities.vehicle.Truck;
import entities.vehicle.Vehicle;
import enums.VehicleType;

public class VehicleFactory {

    static public Vehicle createVehicle(VehicleType vehicleType, String vehicleNbr) {

        return switch (vehicleType) {
            case BIKE -> new Bike(vehicleNbr);
            case CAR -> new Car(vehicleNbr);
            case TRUCK -> new Truck(vehicleNbr);
        };
    }
}
