package entities.parkingSlot;

import entities.vehicle.Vehicle;

public abstract class ParkingSlot {

    private final int floorNbr;
    private final String row;
    private final int pillar;
    private Vehicle vehicle;
    // can define zone also in case exit/entry preference needs to be given while selection

    public ParkingSlot(int floorNbr, String row, int pillar) {
        this.floorNbr = floorNbr;
        this.row = row;
        this.pillar = pillar;
    }

    public String getRow() {
        return row;
    }

    public int getPillar() {
        return pillar;
    }

    public int getFloorNbr() {
        return floorNbr;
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

    @Override
    public String toString() {
        return "[Floor:" + floorNbr + "; " + row + pillar + "]";
    }
}
