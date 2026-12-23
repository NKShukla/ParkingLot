package entities;

import entities.parkingSlot.ParkingSlot;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import factories.SlotFactory;

import java.util.*;

public class ParkingFloor {

    private final int floorNbr;
    private final Map<VehicleType, List<ParkingSlot>> slotMap;

    private ParkingFloor(ParkingFloorBuilder builder) {
        this.floorNbr = builder.floorNbr;

        // deep copy
        this.slotMap = new EnumMap<>(VehicleType.class);
        builder.slotMap.forEach(((vehicleType, parkingSlots) ->
                this.slotMap.put(vehicleType, new ArrayList<>(parkingSlots))));
    }

    public List<ParkingSlot> getAvailableSlots(VehicleType vehicleType) {
        List<ParkingSlot> slots = slotMap.getOrDefault(vehicleType, Collections.emptyList());
        return slots.stream().filter(ParkingSlot::isAvailable).toList();
    }

    public int getFloorNbr() {
        return floorNbr;
    }

    public boolean isSlotAvailable(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.getType();
        return !getAvailableSlots(vehicleType).isEmpty();
    }

    public static class ParkingFloorBuilder {

        private Integer floorNbr;
        private final Map<VehicleType, List<ParkingSlot>> slotMap = new EnumMap<>(VehicleType.class);

        public ParkingFloorBuilder floorNbr(int floorNbr) {
            this.floorNbr = floorNbr;
            return this;
        }

        public ParkingFloorBuilder addSlots(Map<VehicleType, List<String>> slotCountMap) {

            if(this.floorNbr == null)
                throw new IllegalStateException("Floor Nbr is required.");

            slotCountMap.forEach(((vehicleType, slotSpecs) -> {
                List<ParkingSlot> slots = new ArrayList<>();
                String row = slotSpecs.get(0);
                int count = Integer.parseInt(slotSpecs.get(1));

                for(int pillar = 1; pillar <= count; pillar++) {
                    slots.add(SlotFactory.createSlot(vehicleType, this.floorNbr, row, pillar));
                }

                this.slotMap.put(vehicleType, slots);
            }));

            return this;
        }

        public ParkingFloor build() {
            if(this.floorNbr == null)
                throw new IllegalStateException("Floor Nbr is required.");

            return new ParkingFloor(this);
        }
    }
}
