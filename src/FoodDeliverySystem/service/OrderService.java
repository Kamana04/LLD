package FoodDeliverySystem.service;

import FoodDeliverySystem.domain.*;
import FoodDeliverySystem.enums.OrderStatus;
import FoodDeliverySystem.enums.PaymentMethod;
import FoodDeliverySystem.enums.PaymentStatus;
import FoodDeliverySystem.observer.OrderObserver;
import FoodDeliverySystem.strategy.OrderStateManager;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class OrderService {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    private final OrderStateManager stateManager;

    private final PaymentService paymentService;

    private final List<OrderObserver> observers = new ArrayList<>();

    public OrderService(OrderStateManager stateManager, PaymentService paymentService) {
        this.stateManager = stateManager;
        this.paymentService = paymentService;
    }

    public synchronized void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public Order placeOrder(Customer customer, PaymentMethod paymentMethod, String idempotencyKey) {
        Cart cart = customer.getCart();
        if (cart.isEmpty()) throw  new IllegalStateException("Cart is empty");

        List<CartItem> cartItems = cart.getItems();

        List<FoodItem> reserved = new ArrayList<>();

        try {
            for (CartItem item : cartItems) {
                if (!item.getFoodItem().reserve(item.getQuantity())) {
                    throw new IllegalStateException("Insufficient stock: "+item.getFoodItem().getName());
                }
                reserved.add(item.getFoodItem());
            }

            List<OrderItem> orderItems = cartItems.stream()
                    .map(i ->
                            new OrderItem(i.getFoodItem().getId(),
                                    i.getFoodItem().getName(), i.getFoodItem().getPrice(), i.getQuantity()))
                    .toList();

            Order order = new Order(customer.getId(), UUID.randomUUID().toString(),
                    cart.getRestaurantId(), orderItems, customer.getDeliveryAddress());

            orders.put(order.getOrderId(), order);

            changeStatus(order, OrderStatus.PENDING_PAYMENT);

            //paymentservice
            Payment payment = paymentService.pay(order.getOrderId(), order.getTotalAmount(), paymentMethod, idempotencyKey);

            if (payment.getPaymentStatus() == PaymentStatus.FAILED) {
                changeStatus(order, OrderStatus.CANCELLED);
                throw new IllegalArgumentException("Payment failed");
            }

            changeStatus(order, OrderStatus.PLACED);
            cart.clear();
            return order;


        } catch (RuntimeException ex) {
            reserved.forEach(item -> item.release(1));
            throw  ex;
        }
    }

    private void changeStatus(Order order, OrderStatus next) {
        OrderStatus old = order.getStatus();
        //transition
        stateManager.transition(order, next);

        //observer
        for (OrderObserver observer : observers) {
            observer.onOrderStatusChanged(order, old, next);
        }
    }

    public void restaurantAccept(String orderId) {
        Order order = getOrder(orderId);
        changeStatus(order, OrderStatus.ACCEPTED);
    }

    public void startPreparing(String orderId) {
        changeStatus(getOrder(orderId), OrderStatus.PREPARING);
    }
    public void markReady(String orderId) {
        changeStatus(getOrder(orderId), OrderStatus.READY_FOR_PICKUP);
    }

    public void markOutOfDelivery(String orderId) {
        changeStatus(getOrder(orderId), OrderStatus.OUT_FOR_DELIVERY);
    }

    public void markDelivered(String orderId) {
        changeStatus(getOrder(orderId), OrderStatus.DELIVERED);
    }

    public void cancel(String orderId) {
        changeStatus(getOrder(orderId), OrderStatus.CANCELLED);
    }

    private Order getOrder(String orderId) {
        return Optional.ofNullable(orders.get(orderId))
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }
}
