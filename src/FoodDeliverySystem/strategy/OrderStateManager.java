package FoodDeliverySystem.strategy;

import FoodDeliverySystem.domain.Order;
import FoodDeliverySystem.enums.OrderStatus;

import java.util.Map;
import java.util.Set;

public class OrderStateManager {
    private static final Map<OrderStatus, Set<OrderStatus>> ALLOWED = Map.of(
            OrderStatus.CREATED, Set.of(OrderStatus.PENDING_PAYMENT, OrderStatus.CANCELLED),
            OrderStatus.PENDING_PAYMENT, Set.of(OrderStatus.PLACED, OrderStatus.CANCELLED),
            OrderStatus.PLACED, Set.of(OrderStatus.ACCEPTED, OrderStatus.REJECTED, OrderStatus.CANCELLED),
            OrderStatus.ACCEPTED, Set.of(OrderStatus.PREPARING, OrderStatus.CANCELLED),
            OrderStatus.PREPARING, Set.of(OrderStatus.READY_FOR_PICKUP),
            OrderStatus.READY_FOR_PICKUP, Set.of(OrderStatus.OUT_FOR_DELIVERY),
            OrderStatus.OUT_FOR_DELIVERY, Set.of(OrderStatus.DELIVERED),
            OrderStatus.REJECTED, Set.of(), OrderStatus.DELIVERED, Set.of(),
            OrderStatus.CANCELLED, Set.of()
    );

    public void transition(Order order, OrderStatus next) {
        OrderStatus current = order.getStatus();
        if (!ALLOWED.getOrDefault(current, Set.of()).contains(next)) {
            throw new IllegalStateException("Invalid transition: "+ current+ "-> "+ next);

        }
        order.setStatus(next);
    }
}
