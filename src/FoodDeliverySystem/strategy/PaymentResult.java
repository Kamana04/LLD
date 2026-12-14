package FoodDeliverySystem.strategy;

public record PaymentResult(boolean successful, String transacxtionId, String message) {
}
