import entities.ParkingLot;
import entities.Payment;
import entities.Ticket;
import entities.parkingSlot.ParkingSlot;
import entities.paymentMethod.CashPaymentMethod;
import entities.paymentMethod.PaymentMethod;
import entities.vehicle.Bike;
import entities.vehicle.Car;
import entities.vehicle.Vehicle;
import enums.PaymentMode;
import enums.VehicleType;
import factories.PaymentFactory;
import factories.SlotFactory;
import strategies.rateStrategy.FixedRateStrategy;
import strategies.rateStrategy.RateStrategy;
import strategies.slotStrategy.RandomSlotStrategy;
import strategies.slotStrategy.SlotStrategy;

void main() {

    Scanner scanner = new Scanner(System.in);
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Map< VehicleType, List< ParkingSlot >> slotMap = new EnumMap<>(VehicleType.class);
    Map<VehicleType, SlotStrategy > slotStrategyMap = new EnumMap<>(VehicleType.class);
    Map<VehicleType, RateStrategy> rateStrategyMap = new EnumMap<>(VehicleType.class);
    Map<VehicleType, Double> rateMap = new EnumMap<>(VehicleType.class);
    rateMap.put(VehicleType.BIKE, 20.0);
    rateMap.put(VehicleType.CAR, 50.0);
    rateMap.put(VehicleType.TRUCK, 100.0);

    // bike slots
    List<ParkingSlot> bikeSlots = new ArrayList<>();
    bikeSlots.add(SlotFactory.createSlot(VehicleType.BIKE, "A", "1"));
    slotMap.put(VehicleType.BIKE, bikeSlots);
    slotStrategyMap.put(VehicleType.BIKE, new RandomSlotStrategy());
    rateStrategyMap.put(VehicleType.BIKE, new FixedRateStrategy(rateMap));

    // car slots
    List<ParkingSlot> carSlots = new ArrayList<>();
    carSlots.add(SlotFactory.createSlot(VehicleType.CAR, "B", "1"));
    slotMap.put(VehicleType.CAR, carSlots);
    slotStrategyMap.put(VehicleType.CAR, new RandomSlotStrategy());
    rateStrategyMap.put(VehicleType.CAR, new FixedRateStrategy(rateMap));

    // truck slots
    List<ParkingSlot> truckSlots = new ArrayList<>();
    truckSlots.add(SlotFactory.createSlot(VehicleType.TRUCK, "C", "1"));
    slotMap.put(VehicleType.TRUCK, truckSlots);
    slotStrategyMap.put(VehicleType.TRUCK, new RandomSlotStrategy());
    rateStrategyMap.put(VehicleType.TRUCK, new FixedRateStrategy(rateMap));

    ParkingLot parkingLot = new ParkingLot(slotMap, slotStrategyMap, rateStrategyMap);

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
    PaymentMethod paymentMethod1 = PaymentFactory.createPaymentMethod(PaymentMode.CASH);
    Payment payment1 = ticket1 != null ? parkingLot.payAndFreeSlot(ticket1, paymentMethod1): null;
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
