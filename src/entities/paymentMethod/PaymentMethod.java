package entities.paymentMethod;

import enums.PaymentMode;

public abstract class PaymentMethod {

    final private PaymentMode paymentMode;

    protected PaymentMethod(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public abstract void pay(double amount);

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }
}
