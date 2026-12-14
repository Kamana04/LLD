package BlinkinDesign.domain;

import BlinkinDesign.enums.PaymentStatus;

import java.math.BigDecimal;

public class Payment {

    private final String id;
    private final BigDecimal amount;
    private PaymentStatus paymentStatus;

    public Payment(String id, BigDecimal amount) {
        this.id = id;
        this.amount = amount;
        this.paymentStatus = PaymentStatus.FAILED;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getId() {
        return id;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void markSuccess() {
        paymentStatus = PaymentStatus.SUCCESS;
    }
}
