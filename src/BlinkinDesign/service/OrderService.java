package BlinkinDesign.service;

import BlinkinDesign.domain.*;
import BlinkinDesign.enums.OrderStatus;
import BlinkinDesign.enums.PaymentStatus;
import BlinkinDesign.strategy.PaymentStrategy;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private final PaymentService paymentService;
    private final DeliveryService deliveryService;

    public OrderService(DeliveryService deliveryService, PaymentService paymentService) {
        this.deliveryService = deliveryService;
        this.paymentService = paymentService;
    }

    // place order
    public Order placeOrder(Customer customer, Cart cart, DarkStore darkStore, PaymentStrategy strategy) {
        List<CartItem> cartItems = cart.getItems();

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        Inventory inventory = darkStore.getInventory();

        List<OrderItem> orderItems = new ArrayList<>();
        List<CartItem> reservedItems = new ArrayList<>();

        //Step 1: Reserve Inventory
        try {
            for (CartItem item : cartItems) {
                boolean reserved = inventory.reserveStock(item.getProduct().getId(), item.getQuantity());

                if (!reserved) {
                    throw new IllegalStateException("Insufficient stock: "+item.getProduct().getName());
                }

                reservedItems.add(item);

                orderItems.add(new OrderItem(item.getProduct(), item.getQuantity()));

            }

        } catch (RuntimeException ex) {
            //rollback previously reserved inventory
            for (CartItem item : reservedItems) {
                inventory.releaseStock(item.getProduct().getId(), item.getQuantity());
            }
            throw ex;

        }

        //Step 2: Create Order

        Order order = new Order(customer, darkStore, orderItems);

        order.updateStatus(OrderStatus.INVENTORY_RESERVED);
        order.updateStatus(OrderStatus.PAYMENT_PENDING);

        //Step 3: Process payment

        Payment payment = paymentService.processPayment(order.getTotalAmount(), strategy);
        order.setPayment(payment);

        if (payment.getPaymentStatus() != PaymentStatus.SUCCESS) {
            for (CartItem item : reservedItems) {
                inventory.releaseStock(item.getProduct().getId(), item.getQuantity());
            }

            order.updateStatus(OrderStatus.CANCELLED);
            throw new IllegalStateException("Payment failed");
        }

        //Step 4 : confirm inventory reservation
        for (CartItem item : reservedItems) {
            inventory.confirmStock(item.getProduct().getId(), item.getQuantity());
        }

        order.updateStatus(OrderStatus.PAID);
        order.updateStatus(OrderStatus.PREPARING);
        order.updateStatus(OrderStatus.PACKED);

        //Step 5: assign delivery partner
        Delivery delivery = deliveryService.assignDelivery(order);

        System.out.println("Order successfully placed");

        cart.clear();

        return order;


    }
}
