import entities.ParkingLot;
import entities.Payment;
import entities.Ticket;
import entities.paymentMethod.PaymentMethod;
import entities.vehicle.Bike;
import entities.vehicle.Car;
import entities.vehicle.Vehicle;
import enums.PaymentMode;
import enums.VehicleType;
import factories.PaymentFactory;
import strategies.rateStrategy.FixedRateStrategy;
import strategies.rateStrategy.RateStrategy;
import strategies.slotStrategy.RandomSlotStrategy;
import strategies.slotStrategy.SlotStrategy;

void main() {

    //  slotStrategyMa setup for parking lot
    Map<VehicleType, SlotStrategy> slotStrategyMap = new EnumMap<>(VehicleType.class);
    slotStrategyMap.put(VehicleType.BIKE, new RandomSlotStrategy());
    slotStrategyMap.put(VehicleType.CAR, new RandomSlotStrategy());
    slotStrategyMap.put(VehicleType.TRUCK, new RandomSlotStrategy());


    //rateStrategyMap
    Map<VehicleType, Double> rateMap = new EnumMap<>(VehicleType.class);
    rateMap.put(VehicleType.BIKE, 20.0);
    rateMap.put(VehicleType.CAR, 50.0);
    rateMap.put(VehicleType.TRUCK, 100.0);

    Map<VehicleType, RateStrategy> rateStrategyMap = new EnumMap<>(VehicleType.class);
    rateStrategyMap.put(VehicleType.BIKE, new FixedRateStrategy(rateMap));
    rateStrategyMap.put(VehicleType.CAR, new FixedRateStrategy(rateMap));
    rateStrategyMap.put(VehicleType.TRUCK, new FixedRateStrategy(rateMap));


    // create parking lot
    ParkingLot parkingLot = new ParkingLot.ParkingLotBuilder()
            .slotStrategyMap(slotStrategyMap)
            .rateStrategyMap(rateStrategyMap)
            .createFloor(1, Map.of(
                    VehicleType.BIKE, List.of("A", "1")
            ))
            .createFloor(2, Map.of(
                    VehicleType.CAR, List.of("B", "1"),
                    VehicleType.TRUCK, List.of("C", "1")
            ))
            .build();

    // Mock Flow
    // Entry Bike 1
    Bike bike1 = new Bike("DL123456");
    Ticket ticket1 = parkingLot.bookSlot(bike1);
    if(ticket1 != null) {
        System.out.println("Ticket is generated. Vehicle is parked: " + ticket1.getParkingSlot().toString());
    } else {
        System.out.println("Parking Not available.");
    }

    // Entry Car 1
    Car car1 = new Car("DL123457");
    Ticket ticket2 = parkingLot.bookSlot(car1);
    if(ticket2 != null) {
        System.out.println("Ticket is generated. Vehicle is parked: " + ticket2.getParkingSlot().toString());
    } else {
        System.out.println("Parking Not available.");
    }

    // Entry Bike 2 - Not Available
    Bike bike2 = new Bike("DL123458");
    Ticket ticket3 = parkingLot.bookSlot(bike2);
    if(ticket3 != null) {
        System.out.println("Ticket is generated. Vehicle is parked: " + ticket3.getParkingSlot().toString());
    } else {
        System.out.println("Parking Not available.");
    }

    // Pay and Exit B Bike 1
    Vehicle exitVehicle1 = ticket1 != null ? ticket1.getVehicle(): null;
    PaymentMethod paymentMethod1 = PaymentFactory.createPaymentMethod(PaymentMode.CASH);
    Payment payment1 = ticket1 != null ? parkingLot.payAndFreeSlot(ticket1, paymentMethod1): null;
    if(payment1 != null) {
        System.out.println(exitVehicle1.getVehicleNbr() + " exited the parking.");
    } else {
        System.out.println("Payment failed.");
    }

    // Entry Bike 2 - Available
    Ticket ticket4 = parkingLot.bookSlot(bike2);
    if(ticket4 != null) {
        System.out.println("Ticket is generated. Vehicle is parked: " + ticket4.getParkingSlot().toString());
    } else {
        System.out.println("Parking Not available.");
    }

}
