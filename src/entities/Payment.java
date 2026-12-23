package entities;

import entities.paymentMethod.PaymentMethod;
import enums.PaymentMode;

import java.sql.Timestamp;

public class Payment {

    private final Timestamp paymentTime;;
    private final double paymentAmount;
    private final PaymentMethod paymentMethod;

    public Payment(PaymentMethod paymentMethod, Timestamp paymentTime, Double paymentAmount) {
        this.paymentTime = paymentTime;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
    }

    public Timestamp getPaymentTime() {
        return paymentTime;
    }

    public PaymentMode getPaymentMode() {
        return paymentMethod.getPaymentMode();
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void pay() {
        this.paymentMethod.pay(paymentAmount);
    }
}
