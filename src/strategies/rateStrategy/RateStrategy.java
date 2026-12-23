package strategies.rateStrategy;

import enums.VehicleType;

public interface RateStrategy {
    public double calculateAmount(VehicleType vehicleType, long durationInMs);
}
