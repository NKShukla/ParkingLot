package entities;

import entities.parkingSlot.ParkingSlot;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import strategies.paymentStrategy.PaymentStrategy;
import strategies.slotStrategy.SlotStrategy;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingLot {

    private Map<VehicleType, List<ParkingSlot>> slotMap;
    private Map<VehicleType, SlotStrategy> slotStrategyMap;
    private Map<VehicleType, PaymentStrategy> paymentStrategyMap;

    public ParkingLot(Map<VehicleType, List<ParkingSlot>> slotMap,
                      Map<VehicleType, SlotStrategy> slotStrategyMap,
                      Map<VehicleType, PaymentStrategy> paymentStrategyMap) {
        this.slotMap = slotMap;
        this.slotStrategyMap = slotStrategyMap;
        this.paymentStrategyMap = paymentStrategyMap;
    }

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
        PaymentStrategy paymentStrategy = paymentStrategyMap.get(vehicleType);

        if(availableSlots.isEmpty() || slotStrategy == null || paymentStrategy == null)
            return null;

        ParkingSlot availableSlot = slotStrategy.findSlot(availableSlots);
        availableSlot.parkVehicle(vehicle);

        Timestamp entryTime = Timestamp.valueOf(LocalDateTime.now());
        return new Ticket(availableSlot, entryTime, paymentStrategy);
    }

    public synchronized Payment payAndFreeSlot(Ticket ticket) {

        Payment payment = ticket.pay();
        if(payment != null) {
            ParkingSlot slot = ticket.getParkingSlot();
            slot.freeSlot();
        }

        return payment;
    }
}
