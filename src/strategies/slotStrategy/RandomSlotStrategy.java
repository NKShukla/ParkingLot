package strategies.slotStrategy;

import entities.parkingSlot.ParkingSlot;

import java.util.List;
import java.util.Random;

public class RandomSlotStrategy implements SlotStrategy {

    private final Random random;

    public RandomSlotStrategy() {
        this.random = new Random();
    }

    public ParkingSlot findSlot(List<ParkingSlot> slots) {
        if(slots.isEmpty()) {
            return null;
        }

        int slotCount = slots.size();
        int pickedSlot = random.nextInt(slotCount);

        return slots.get(pickedSlot);
    }
}
