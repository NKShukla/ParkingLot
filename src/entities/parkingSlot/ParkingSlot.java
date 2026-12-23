package entities.parkingSlot;

import entities.vehicle.Vehicle;

public abstract class ParkingSlot {

    private final String row;
    private final String pillar;
    private Vehicle vehicle;
    // can define zone also in case exit/entry preference needs to be given while selection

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

    public void parkVehicle(Vehicle vehicle) {
        if(isAvailable()) {
            this.vehicle = vehicle;
        }
    }

    public void freeSlot() {
        this.vehicle = null;
    }
}
