package BlinkinDesign.strategy;

import java.math.BigDecimal;

public class CashOnDelivery implements PaymentStrategy{
    @Override
    public boolean pay(BigDecimal amount) {
        System.out.println("COD payment: " + amount);
        return true;
    }
}
