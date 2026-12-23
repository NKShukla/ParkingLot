package factories;

import entities.parkingSlot.BikeParkingSlot;
import entities.parkingSlot.CarParkingSlot;
import entities.parkingSlot.ParkingSlot;
import entities.parkingSlot.TruckParkingSlot;
import enums.VehicleType;

public class SlotFactory {

    static public ParkingSlot createSlot(VehicleType vehicleType, int floorNbr, String row, int pillar) {

        return switch (vehicleType) {
            case BIKE -> new BikeParkingSlot(floorNbr, row, pillar);
            case CAR -> new CarParkingSlot(floorNbr, row, pillar);
            case TRUCK -> new TruckParkingSlot(floorNbr, row,pillar);
        };
    }
}
