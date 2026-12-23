package entities;

import enums.PaymentMode;

import java.sql.Timestamp;

public class Payment {

    private final Timestamp paymentTime;
    private final PaymentMode paymentMode;
    private final double paymentAmount;

    public Payment(Timestamp paymentTime, PaymentMode paymentMode, Double paymentAmount) {
        this.paymentTime = paymentTime;
        this.paymentMode = paymentMode;
        this.paymentAmount = paymentAmount;
    }

    public Timestamp getPaymentTime() {
        return paymentTime;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }
}
