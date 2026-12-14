package FoodDeliverySystem.service;

import FoodDeliverySystem.domain.Payment;
import FoodDeliverySystem.enums.PaymentMethod;
import FoodDeliverySystem.enums.PaymentStatus;
import FoodDeliverySystem.strategy.PaymentResult;
import FoodDeliverySystem.strategy.PaymentStrategyFactory;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentService {

    private final PaymentStrategyFactory paymentStrategyFactory;
    private final Map<String, Payment> paymentsByOrder = new ConcurrentHashMap<>();


    public PaymentService(PaymentStrategyFactory paymentStrategyFactory) {
        this.paymentStrategyFactory = paymentStrategyFactory;
    }

    public Payment pay(String orderId, BigDecimal amount, PaymentMethod method, String idempotencyKey) {
        Payment existing = paymentsByOrder.get(orderId);
        if (existing != null) return existing;
        PaymentResult result = paymentStrategyFactory.getStrategy(method).pay(amount, idempotencyKey);
        Payment payment = new Payment(UUID.randomUUID().toString(), orderId,
                result.transacxtionId(), amount, method,
                result.successful() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        Payment previous = paymentsByOrder.putIfAbsent(orderId, payment);
        return previous == null ?  payment : previous;
    }

    public Optional<Payment> findByOrderId(String orderId) {
        return Optional.ofNullable(paymentsByOrder.get(orderId));
    }


}
