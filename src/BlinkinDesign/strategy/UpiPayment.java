package BlinkinDesign.strategy;

import java.math.BigDecimal;

public class UpiPayment implements PaymentStrategy{
    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println("UPI payment: " + amount);
        return true;
    }
}
