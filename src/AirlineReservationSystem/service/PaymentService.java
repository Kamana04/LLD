package AirlineReservationSystem.service;

import AirlineReservationSystem.strategy.PaymentStrategy;

import java.math.BigDecimal;

public class PaymentService {

    public boolean processPayment(BigDecimal amount, PaymentStrategy paymentStrategy) {
        return paymentStrategy.pay(amount);
    }
}
