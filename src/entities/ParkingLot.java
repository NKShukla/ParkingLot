package entities;

import entities.parkingSlot.ParkingSlot;
import entities.paymentMethod.PaymentMethod;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import strategies.rateStrategy.RateStrategy;
import strategies.slotStrategy.SlotStrategy;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingLot {

    private List<ParkingFloor> floors;
    private Map<VehicleType, SlotStrategy> slotStrategyMap;
    private Map<VehicleType, RateStrategy> rateStrategyMap;

    private ParkingLot(ParkingLotBuilder builder) {
        this.floors = builder.floors;

        this.slotStrategyMap = new EnumMap<>(VehicleType.class);
        this.slotStrategyMap.putAll(builder.slotStrategyMap);

        this.rateStrategyMap = new EnumMap<>(VehicleType.class);
        this.rateStrategyMap.putAll(builder.rateStrategyMap);
    }

    private List<ParkingSlot> getAvailableSlots(VehicleType vehicleType) {
        List<ParkingSlot> slots = new ArrayList<>();
        for(ParkingFloor floor: floors) {
            List<ParkingSlot> floorSlots = floor.getAvailableSlots(vehicleType);
            if(!floorSlots.isEmpty()) {
                slots.addAll(floorSlots);
            }
        }
        return slots;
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

    public static class ParkingLotBuilder {

        private List<ParkingFloor> floors = new ArrayList<>();
        private Map<VehicleType, SlotStrategy> slotStrategyMap = new EnumMap<>(VehicleType.class);
        private Map<VehicleType, RateStrategy> rateStrategyMap = new EnumMap<>(VehicleType.class);

        public ParkingLotBuilder slotStrategyMap(Map<VehicleType, SlotStrategy> slotStrategyMap) {
            this.slotStrategyMap = slotStrategyMap;
            return this;
        }

        public ParkingLotBuilder rateStrategyMap(Map<VehicleType, RateStrategy> rateStrategyMap) {
            this.rateStrategyMap = rateStrategyMap;
            return this;
        }

        public ParkingLotBuilder createFloor(int floorNbr, Map<VehicleType, List<String>> slotCountMap) {

            ParkingFloor newFloor = new ParkingFloor.ParkingFloorBuilder()
                    .floorNbr(floorNbr)
                    .addSlots(slotCountMap)
                    .build();
            this.floors.add(newFloor);
            return this;
        }

        public ParkingLot build() {
            return new ParkingLot(this);
        }
    }
}
