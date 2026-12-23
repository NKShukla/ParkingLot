package enums;

public enum VehicleType {
    BIKE("Bike"),
    CAR("Car"),
    TRUCK("Truck");

    private final String displayValue;

    VehicleType(String displayValue) {
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }
}

