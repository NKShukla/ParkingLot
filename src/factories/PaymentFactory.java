package factories;

import entities.paymentMethod.CardPaymentMethod;
import entities.paymentMethod.CashPaymentMethod;
import entities.paymentMethod.PaymentMethod;
import entities.paymentMethod.UPIPaymentMethod;
import enums.PaymentMode;

public class PaymentFactory {

    static public PaymentMethod createPaymentMethod(PaymentMode mode) {

        return switch (mode) {
            case CASH -> new CashPaymentMethod();
            case CARD -> new CardPaymentMethod();
            case UPI -> new UPIPaymentMethod();
        };
    }
}
