package entities.parkingSlot;

import entities.vehicle.Vehicle;

public abstract class ParkingSlot {

    private final String row;
    private final String pillar;
    private Vehicle vehicle;

    public ParkingSlot(String row, String pillar) {
        this.row = row;
        this.pillar = pillar;
    }

    public String getRow() {
        return row;
    }

    public String getPillar() {
        return pillar;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public boolean parkVehicle(Vehicle vehicle) {
        if(isAvailable()) {
            this.vehicle = vehicle;
            return true;
        } else {
            return false;
        }
    }

    public void freeSlot() {
        this.vehicle = null;
    }
}
