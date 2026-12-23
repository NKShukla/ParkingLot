package entities.paymentMethod;

import enums.PaymentMode;

public class CashPaymentMethod extends PaymentMethod {

    public CashPaymentMethod() {
        super(PaymentMode.CASH);
    }

    public void pay(double amount) {

        System.out.println(amount + " is paid by " + getPaymentMode().getDisplayValue());
        // exact logic
    }
}
