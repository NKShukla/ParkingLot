import entities.ParkingLot;
import entities.Payment;
import entities.Ticket;
import entities.parkingSlot.ParkingSlot;
import entities.vehicle.Bike;
import entities.vehicle.Car;
import entities.vehicle.Vehicle;
import enums.VehicleType;
import factories.SlotFactory;
import strategies.paymentStrategy.FixedPaymentStrategy;
import strategies.paymentStrategy.PaymentStrategy;
import strategies.slotStrategy.RandomSlotStrategy;
import strategies.slotStrategy.SlotStrategy;

void main() {

    Scanner scanner = new Scanner(System.in);
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Map< VehicleType, List< ParkingSlot >> slotMap = new HashMap<>();
    Map<VehicleType, SlotStrategy > slotStrategyMap = new HashMap<>();
    Map<VehicleType, PaymentStrategy > paymentStrategyMap = new HashMap<>();

    // bike slots
    List<ParkingSlot> bikeSlots = new ArrayList<>();
    bikeSlots.add(SlotFactory.createSlot(VehicleType.BIKE, "A", "1"));
    slotMap.put(VehicleType.BIKE, bikeSlots);
    slotStrategyMap.put(VehicleType.BIKE, new RandomSlotStrategy());
    paymentStrategyMap.put(VehicleType.BIKE, new FixedPaymentStrategy(scanner, 10.00));

    // car slots
    List<ParkingSlot> carSlots = new ArrayList<>();
    carSlots.add(SlotFactory.createSlot(VehicleType.CAR, "B", "1"));
    slotMap.put(VehicleType.CAR, carSlots);
    slotStrategyMap.put(VehicleType.CAR, new RandomSlotStrategy());
    paymentStrategyMap.put(VehicleType.CAR, new FixedPaymentStrategy(scanner, 20.00));

    // truck slots
    List<ParkingSlot> truckSlots = new ArrayList<>();
    truckSlots.add(SlotFactory.createSlot(VehicleType.TRUCK, "C", "1"));
    slotMap.put(VehicleType.TRUCK, truckSlots);
    slotStrategyMap.put(VehicleType.TRUCK, new RandomSlotStrategy());
    paymentStrategyMap.put(VehicleType.TRUCK, new FixedPaymentStrategy(scanner, 50.00));

    ParkingLot parkingLot = new ParkingLot(slotMap, slotStrategyMap, paymentStrategyMap);

    // Entry Bike 1
    Bike bike1 = new Bike("DL123456");
    Ticket ticket1 = parkingLot.bookSlot(bike1);
    if(ticket1 != null) {
        System.out.println("Ticket is generated");
    } else {
        System.out.println("Parking Not available");
    }

    // Entry Car 1
    Car car1 = new Car("DL123457");
    Ticket ticket2 = parkingLot.bookSlot(car1);
    if(ticket2 != null) {
        System.out.println("Ticket is generated");
    } else {
        System.out.println("Parking Not available");
    }

    // Entry Bike 2 - Not Available
    Bike bike2 = new Bike("DL123458");
    Ticket ticket3 = parkingLot.bookSlot(bike2);
    if(ticket3 != null) {
        System.out.println("Ticket is generated");
    } else {
        System.out.println("Parking Not available");
    }

    // Pay and Exit B Bike 1
    Vehicle exitVehicle1 = ticket1 != null ? ticket1.getVehicle(): null;
    Payment payment1 = ticket1 != null ? parkingLot.payAndFreeSlot(ticket1): null;
    if(payment1 != null) {
        System.out.println(exitVehicle1.getVehicleNbr() + " exited the parking.");
    } else {
        System.out.println("Payment failed");
    }

    // Entry Bike 2 - Available
    Ticket ticket4 = parkingLot.bookSlot(bike2);
    if(ticket4 != null) {
        System.out.println("Ticket is generated");
    } else {
        System.out.println("Parking Not available");
    }

}
