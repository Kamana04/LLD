package BlinkinDesign.domain;

import BlinkinDesign.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Order {

    private final String id;
    private final Customer customer;
    private final DarkStore darkStore;
    private final List<OrderItem> items;
    private final BigDecimal totalAmount;

    private OrderStatus orderStatus;
    private Payment payment;

    public Order(Customer customer, DarkStore darkStore, List<OrderItem> items) {
        this.customer = customer;
        this.id = UUID.randomUUID().toString();
        this.darkStore = darkStore;
        this.items = items;
        this.totalAmount = items.stream()
                .map(OrderItem::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        this.orderStatus = OrderStatus.CREATED;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    // update status
    public void updateStatus(OrderStatus newStatus) {
        //simplified state transition
        if (orderStatus == OrderStatus.CANCELLED || orderStatus == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Order is already completed");
        }
        this.orderStatus = newStatus;
    }

    public void printOrder() {
        System.out.println("Order ID: " + id);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total: " + totalAmount);
        System.out.println("Status: " + orderStatus);
    }
}
