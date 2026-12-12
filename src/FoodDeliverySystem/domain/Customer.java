package FoodDeliverySystem.domain;

public class Customer extends User{

    private final String deliveryAddress;
    private final Cart cart;

    public Customer(String id, String name, String phone, Cart cart, String deliveryAddress) {
        super(id, name, phone);
        this.cart = new Cart(id);
        this.deliveryAddress = deliveryAddress;
    }

    public Cart getCart() {
        return cart;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }
}
