package strategies.paymentStrategy;

import entities.Payment;

import java.sql.Timestamp;

public interface PaymentStrategy {
    public Payment pay(Timestamp entryTime, Timestamp exitTime);
}
