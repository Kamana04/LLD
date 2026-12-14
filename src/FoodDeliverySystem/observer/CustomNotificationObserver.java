package FoodDeliverySystem.observer;

import FoodDeliverySystem.domain.Order;
import FoodDeliverySystem.enums.OrderStatus;

public class CustomNotificationObserver implements OrderObserver{
    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {

        System.out.println("[Notification order "+ order.getOrderId()+ ": "+ oldStatus+ "-> "+ newStatus);

    }
}
