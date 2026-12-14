package FoodDeliverySystem.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {

    PaymentResult pay(BigDecimal amount, String idempotencyKey);
}
