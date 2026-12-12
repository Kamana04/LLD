package FoodDeliverySystem.domain;

import FoodDeliverySystem.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final String orderId;
    private final String customerId;
    private final String restaurantId;
    private final String deliveryAddress;

    private final List<OrderItem> items;

   // private final BigDecimal totalAmount;
    private final Instant createdAt = Instant.now();

    private OrderStatus status;

    public Order(String customerId, String orderId, String restaurantId, List<OrderItem> items, String deliveryAddress) {
        this.customerId = customerId;
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.items = new ArrayList<>(items);
        this.deliveryAddress = deliveryAddress;
       /* this.totalAmount = items.stream()
                .map(OrderItem::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);*/
        this.status = OrderStatus.CREATED;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public OrderStatus getStatus() {
        return status;
    }

   /* public BigDecimal getTotalAmount() {
        return totalAmount;
    }*/
}
