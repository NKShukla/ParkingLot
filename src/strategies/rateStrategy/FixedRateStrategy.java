package strategies.rateStrategy;

import enums.VehicleType;

import java.util.EnumMap;
import java.util.Map;

public class FixedRateStrategy implements RateStrategy {

    private final Map<VehicleType, Double> hourlyRateMap;

    public FixedRateStrategy(Map<VehicleType, Double> rateMap) {
        this.hourlyRateMap = rateMap;
    }

    public double calculateAmount(VehicleType vehicleType, long durationInMs) {

        // check if vehicle type exists in the map, have default or exception

        double hours = Math.ceil((double) durationInMs / 3600000 );
        double hourlyRate = hourlyRateMap.getOrDefault(vehicleType, 10.00); // default value
        double paymentAmount = hours * hourlyRate;
        System.out.println("Total Payment Amount: " + paymentAmount);

        return paymentAmount;
    }
}
