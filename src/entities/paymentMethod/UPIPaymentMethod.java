package entities.paymentMethod;

import enums.PaymentMode;

public class UPIPaymentMethod extends PaymentMethod {

    public UPIPaymentMethod() {
        super(PaymentMode.UPI);
    }

    public void pay(double amount) {
        System.out.println(amount + " is paid by " + getPaymentMode().getDisplayValue());

        // exact logic
    }
}
