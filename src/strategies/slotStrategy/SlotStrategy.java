package strategies.slotStrategy;

import entities.parkingSlot.ParkingSlot;

import java.util.List;

public interface SlotStrategy {

    public ParkingSlot findSlot(List<ParkingSlot> slots);
}
