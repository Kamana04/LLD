package FoodDeliverySystem.strategy;

import java.math.BigDecimal;
import java.util.UUID;

public class CardPayment implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount, String idempotencyKey) {
        System.out.println("Processing card payment of Rs. " + amount);
        return new PaymentResult(true, "CARD-" + UUID.randomUUID(), "Payment successful");
    }
}
