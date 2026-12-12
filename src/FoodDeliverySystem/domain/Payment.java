package FoodDeliverySystem.domain;

import FoodDeliverySystem.enums.PaymentMethod;
import FoodDeliverySystem.enums.PaymentStatus;

import java.math.BigDecimal;

public class Payment {

    private final String id;
    private final String orderId;
    private final String transactionId;
    private final BigDecimal amount;
    private final PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

    public Payment(String id, String orderId, String transactionId, BigDecimal amount, PaymentMethod paymentMethod, PaymentStatus paymentStatus) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getId() {
        return id;
    }

    public String getOrderId() {
        return orderId;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }
}
