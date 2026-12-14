package BlinkinDesign.service;

import BlinkinDesign.domain.Payment;
import BlinkinDesign.strategy.PaymentStrategy;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentService {

    public Payment processPayment(BigDecimal amount, PaymentStrategy paymentStrategy) {
        Payment payment = new Payment(UUID.randomUUID().toString(), amount);
        boolean success = paymentStrategy.pay(amount);

        if (success) {
            payment.markSuccess();
        }
        return payment;

    }
}
