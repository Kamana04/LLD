package FoodDeliverySystem.strategy;

import FoodDeliverySystem.enums.PaymentMethod;

public class PaymentStrategyFactory {

    public PaymentStrategy getStrategy(PaymentMethod method) {
        return switch (method) {
            case UPI -> new UpiPayment();
            case DEBIT_CARD -> new CardPayment();
            case CASH_ON_DELIVERY -> new CashOnDelivery();
        };
    }
}
