package BlinkinDesign.main;

import BlinkinDesign.domain.*;
import BlinkinDesign.enums.Category;
import BlinkinDesign.service.DeliveryService;
import BlinkinDesign.service.OrderService;
import BlinkinDesign.service.PaymentService;
import BlinkinDesign.strategy.FirstAvailablePartnerStrategy;
import BlinkinDesign.strategy.PaymentStrategy;
import BlinkinDesign.strategy.UpiPayment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BlinkitApplication {
    public static void main(String[] args) {

        //1. Create customer
        Customer customer = new Customer("C1", "Kamana");

        //2. Create products
        Product milk = new Product(Category.DAIRY, "P1", "Milk",new BigDecimal(60));
        Product bread = new Product(Category.SNACKS, "P2", "Bread",new BigDecimal(50));
        Product eggs = new Product(Category.DAIRY, "P3", "Eggs",new BigDecimal(40));

        //3. Create inventory
        Inventory inventory  = new Inventory();
        inventory.addProduct(milk, 2);
        inventory.addProduct(bread,3);
        inventory.addProduct(eggs, 6);

        //4. Create darkstore
        DarkStore darkStore = new DarkStore("D1", "Blinkit GM Palya", "Bengaluru", inventory);

        //5. Create cart
        Cart cart = new Cart(customer, "CART1");

        cart.addItem(milk, 2);
        cart.addItem(bread,1);
        cart.addItem(eggs, 3);

        System.out.println("Cart total: "+cart.calculateTotal());

        //6. Create delivery partners
        List<DeliveryPartner> partners = new ArrayList<>();

        partners.add(new DeliveryPartner("DP1","Amit"));
        partners.add(new DeliveryPartner("DP2", "Raj"));

        //7. Create services
        PaymentService paymentService = new PaymentService();
        DeliveryService deliveryService = new DeliveryService(new FirstAvailablePartnerStrategy(), partners);

        OrderService orderService = new OrderService(deliveryService, paymentService);

        //8. Select payment strategy
        PaymentStrategy strategy = new UpiPayment();

        //9. Place order
        Order order = orderService.placeOrder(customer, cart, darkStore, strategy);

        //10. Print order
        order.printOrder();
    }
}
