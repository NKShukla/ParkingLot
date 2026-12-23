package factories;

import entities.parkingSlot.BikeParkingSlot;
import entities.parkingSlot.CarParkingSlot;
import entities.parkingSlot.ParkingSlot;
import entities.parkingSlot.TruckParkingSlot;
import enums.VehicleType;

public class SlotFactory {

    static public ParkingSlot createSlot(VehicleType vehicleType, String row, String pillar) {

        ParkingSlot slot;

        switch (vehicleType) {
            case BIKE -> slot = new BikeParkingSlot(row, pillar);
            case CAR -> slot = new CarParkingSlot(row, pillar);
            case TRUCK -> slot = new TruckParkingSlot(row,pillar);
            default -> throw new IllegalArgumentException("Vehicle Type Not Supported");
        }

        return slot;
    }
}
