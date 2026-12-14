package BlinkinDesign.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart {

    private final String id;
    private final Customer customer;
    private final Map<String, CartItem> itemMap = new HashMap<>();

    public Cart(Customer customer, String id) {
        this.customer = customer;
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getId() {
        return id;
    }


    // add item
    public void addItem(Product product, int quantity) {
        CartItem existing = itemMap.get(product.getId());

        if (existing != null) {
            existing.updateQuantity(existing.getQuantity()+quantity);
        } else {
            itemMap.put(product.getId(), new CartItem(product, quantity));
        }

    }

    // remove item
    public void removeItem(String productId) {
        itemMap.remove(productId);
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(itemMap.values());
    }

    //calculate total
    public BigDecimal calculateTotal() {
        return itemMap.values().stream()
                .map(CartItem::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void clear() {
        itemMap.clear();
    }
}
