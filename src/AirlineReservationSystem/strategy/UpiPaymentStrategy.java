package AirlineReservationSystem.strategy;

import java.math.BigDecimal;

public class UpiPaymentStrategy implements PaymentStrategy{
    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println(
                "Processing UPI payment: " + amount
        );

        return true;
    }
}
