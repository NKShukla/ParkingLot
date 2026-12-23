package entities;

import entities.parkingSlot.ParkingSlot;
import entities.paymentMethod.PaymentMethod;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import strategies.rateStrategy.RateStrategy;
import strategies.slotStrategy.SlotStrategy;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    private Map<VehicleType, List<ParkingSlot>> slotMap;
    private Map<VehicleType, SlotStrategy> slotStrategyMap;
    private Map<VehicleType, RateStrategy> rateStrategyMap;

    public ParkingLot(Map<VehicleType, List<ParkingSlot>> slotMap,
                      Map<VehicleType, SlotStrategy> slotStrategyMap,
                      Map<VehicleType, RateStrategy> rateStrategyMap) {
        this.slotMap = slotMap;
        this.slotStrategyMap = slotStrategyMap;
        this.rateStrategyMap = rateStrategyMap;
    }

    // can have setter to update strategies per vehicle type

    private List<ParkingSlot> getAvailableSlots(VehicleType vehicleType) {
        List<ParkingSlot> slots = slotMap.get(vehicleType);
        return slots.stream().filter(ParkingSlot::isAvailable).toList();
    }

    public boolean isSlotAvailable(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.getType();
        return !getAvailableSlots(vehicleType).isEmpty();
    }

    public synchronized Ticket bookSlot(Vehicle vehicle) {

        VehicleType vehicleType = vehicle.getType();
        List<ParkingSlot> availableSlots = getAvailableSlots(vehicleType);
        SlotStrategy slotStrategy = slotStrategyMap.get(vehicleType);
        RateStrategy rateStrategy = rateStrategyMap.get(vehicleType);

        if(availableSlots.isEmpty() || slotStrategy == null || rateStrategy == null)
            return null;

        ParkingSlot availableSlot = slotStrategy.findSlot(availableSlots);
        availableSlot.parkVehicle(vehicle);

        Timestamp entryTime = Timestamp.valueOf(LocalDateTime.now());
        return new Ticket(availableSlot, entryTime, rateStrategy);
    }

    public synchronized Payment payAndFreeSlot(Ticket ticket, PaymentMethod paymentMethod) {

        if(ticket.isPaid()) {
            return ticket.getPayment();
        }

        Payment payment = ticket.pay(paymentMethod);
        if(payment != null) {
            ParkingSlot slot = ticket.getParkingSlot();
            slot.freeSlot();
        }

        return payment;
    }
}
