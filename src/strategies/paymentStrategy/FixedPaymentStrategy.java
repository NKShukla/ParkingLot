package strategies.paymentStrategy;

import entities.Payment;
import enums.PaymentMode;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Scanner;

import static enums.PaymentMode.CASH;

public class FixedPaymentStrategy implements PaymentStrategy {

    private final double hourlyRate;
    private final Scanner scanner;

    public FixedPaymentStrategy(Scanner scanner, double rate) {
        this.hourlyRate = rate;
        this.scanner = scanner;
    }

    public Payment pay(Timestamp entryTime, Timestamp exitTime) {

        long parkedTimeMs = exitTime.getTime() - entryTime.getTime();
        double hours = Math.ceil((double) parkedTimeMs / 3600000 );

        double paymentAmount = hours * hourlyRate;
        System.out.println("Total Payment Amount: " + paymentAmount);
        PaymentMode paymentMode = CASH; // hardcoded, but take input from user
        Timestamp paymentTime = Timestamp.valueOf(LocalDateTime.now());
        return new Payment(paymentTime, paymentMode, paymentAmount);
    }
}
