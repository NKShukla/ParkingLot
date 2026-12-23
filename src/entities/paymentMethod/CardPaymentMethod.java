package entities.paymentMethod;

import enums.PaymentMode;

public class CardPaymentMethod extends PaymentMethod {

    public CardPaymentMethod() {
        super(PaymentMode.CARD);
    }

    public void pay(double amount) {

        System.out.println(amount + " is paid by " + getPaymentMode().getDisplayValue());
        // exact logic
    }
}
