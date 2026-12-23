package enums;

public enum PaymentMode {
    UPI("UPI"),
    CASH("Cash"),
    CARD("Card");

    private final String displayValue;

    PaymentMode(String displayValue) {
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }
}
