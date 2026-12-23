package entities;

import entities.parkingSlot.ParkingSlot;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import strategies.paymentStrategy.PaymentStrategy;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Ticket {

    private final ParkingSlot parkingSlot;
    private final Timestamp entryTime;
    private final PaymentStrategy paymentStrategy;
    private Payment payment;

    public Ticket(ParkingSlot parkingSlot, Timestamp entryTime, PaymentStrategy paymentStrategy) {
        this.parkingSlot = parkingSlot;
        this.entryTime = entryTime;
        this.paymentStrategy = paymentStrategy;
        this.payment = null;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public Timestamp getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return this.parkingSlot.getVehicle();
    }

    public boolean isPaid() {
        return payment != null;
    }

    public Payment pay() {

        Vehicle vehicle = getVehicle();
        if(vehicle == null)
            return null;

        VehicleType vehicleType = vehicle.getType();
        Timestamp exitTime = Timestamp.valueOf(LocalDateTime.now());
        this.payment = paymentStrategy.pay(entryTime, exitTime);

        return this.payment;
    }
}
