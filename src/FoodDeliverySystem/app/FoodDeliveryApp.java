package FoodDeliverySystem.app;

import FoodDeliverySystem.domain.*;
import FoodDeliverySystem.enums.PaymentMethod;
import FoodDeliverySystem.observer.CustomNotificationObserver;
import FoodDeliverySystem.service.CartService;
import FoodDeliverySystem.service.DeliveryService;
import FoodDeliverySystem.service.OrderService;
import FoodDeliverySystem.service.PaymentService;
import FoodDeliverySystem.strategy.OrderStateManager;
import FoodDeliverySystem.strategy.PaymentStrategyFactory;

import java.math.BigDecimal;

public class FoodDeliveryApp {
    public static void main(String[] args) {
        //Create Restaurant and Menu

        Menu menu = new Menu();
        menu.addItem(new FoodItem(new BigDecimal("299.00"), "F1", "Pizza", 10));
        menu.addItem(new FoodItem(new BigDecimal("399.00"), "F2", "Burger", 20));

        Restaurant restaurant = new Restaurant("R1", "Food corner", menu);

        // Register customer
        Customer customer = new Customer("C1", "Kamana", "89765678543", "Bengauluru");

        // Create services
        CartService cartService = new CartService();
        PaymentService paymentService = new PaymentService(new PaymentStrategyFactory());
        OrderService orderService = new OrderService(new OrderStateManager(), paymentService);
        DeliveryService deliveryService = new DeliveryService();
        orderService.addObserver(new CustomNotificationObserver());

        //Add food to cart
        cartService.addItem(customer, restaurant, "F1", 1);
        cartService.addItem(customer, restaurant, "F2", 2);
        System.out.println("Cart total: Rs. "+ customer.getCart().getTotal());

        //Place order and pay
        Order order = orderService.placeOrder(customer, PaymentMethod.UPI, "ORDER-REQUEST-001");
        System.out.println("Order created: "+ order.getOrderId()+ " Total: Rs "+ order.getTotalAmount());

        //Restaurant prepares order
        orderService.restaurantAccept(order.getOrderId());
        orderService.startPreparing(order.getOrderId());
        orderService.markReady(order.getOrderId());

        //Assign delivery partner
        DeliveryPartner deliveryPartner = new DeliveryPartner("D1", "Ravi", "7878543579");
        deliveryService.registerPartner(deliveryPartner);
        Delivery delivery = deliveryService.assign(order.getOrderId());
        System.out.println("Delivery assigned to: "+delivery.getDeliveryPartner().getName());

        //Complete delivery
        orderService.markOutOfDelivery(order.getOrderId());
        deliveryService.complete(order.getOrderId());
        orderService.markDelivered(order.getOrderId());
        System.out.println("Final order status: "+order.getStatus());
    }
}
