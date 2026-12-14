package FoodDeliverySystem.observer;

import FoodDeliverySystem.domain.Order;
import FoodDeliverySystem.enums.OrderStatus;

public interface OrderObserver {

    void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
