package FoodDeliverySystem.strategy;

import java.math.BigDecimal;
import java.util.UUID;

public class UpiPayment implements PaymentStrategy {
    @Override
    public PaymentResult pay(BigDecimal amount, String idempotencyKey) {
        System.out.println("Processing UPI payment of Rs. " + amount);
        return new PaymentResult(true, "UPI-" + UUID.randomUUID(), "Payment successful");
    }
}
