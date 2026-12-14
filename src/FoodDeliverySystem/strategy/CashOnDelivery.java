package FoodDeliverySystem.strategy;

import java.math.BigDecimal;
import java.util.UUID;

public class CashOnDelivery implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount, String idempotencyKey) {
        System.out.println("Processing cash on delivery payment of Rs. " + amount);
        return new PaymentResult(true, "CASH_ON_DELIVERY-" + UUID.randomUUID(), "Payment successful");
    }
}
