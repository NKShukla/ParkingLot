package entities;

import entities.parkingSlot.ParkingSlot;
import entities.paymentMethod.PaymentMethod;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import strategies.rateStrategy.RateStrategy;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Ticket {

    private final ParkingSlot parkingSlot;
    private final Timestamp entryTime;
    private final RateStrategy rateStrategy;
    private Payment payment;

    public Ticket(ParkingSlot parkingSlot, Timestamp entryTime, RateStrategy rateStrategy) {
        this.parkingSlot = parkingSlot;
        this.entryTime = entryTime;
        this.rateStrategy = rateStrategy;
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

    public Payment getPayment() {
        return payment;
    }

    public Payment pay(PaymentMethod paymentMethod) {

        if(isPaid())
            return payment;

        Vehicle vehicle = getVehicle();
        if(vehicle == null)
            return null;

        // calc amount
        VehicleType vehicleType = vehicle.getType();
        Timestamp exitTime = Timestamp.valueOf(LocalDateTime.now());
        long duration = exitTime.getTime() - entryTime.getTime();
        double amount = rateStrategy.calculateAmount(vehicleType, duration);

        // do the payment
        Payment payment = new Payment(paymentMethod, exitTime, amount);
        payment.pay();
        return this.payment = payment;
    }
}
