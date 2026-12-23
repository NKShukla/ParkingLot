package factories;

import entities.parkingSlot.BikeParkingSlot;
import entities.parkingSlot.CarParkingSlot;
import entities.parkingSlot.ParkingSlot;
import entities.parkingSlot.TruckParkingSlot;
import enums.VehicleType;

public class SlotFactory {

    static public ParkingSlot createSlot(VehicleType vehicleType, String row, String pillar) {

        return switch (vehicleType) {
            case BIKE -> new BikeParkingSlot(row, pillar);
            case CAR -> new CarParkingSlot(row, pillar);
            case TRUCK -> new TruckParkingSlot(row,pillar);
        };
    }
}
