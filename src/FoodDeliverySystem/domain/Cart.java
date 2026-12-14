package FoodDeliverySystem.domain;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart {

    //Identifies which customer's cart this is.
    //We use final because the cart belongs to the same customer throughout its lifecycle.
    private final String customerId;

    private final Map<String, CartItem> items = new HashMap<>();

    //Identifies the restaurant from which the customer is ordering.
    private String restaurantId;

    public Cart(String customerId) {
        this.customerId = customerId;
    }

    public List<CartItem> getItems() {
        return List.copyOf(items.values());
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    // add item
    public synchronized void addItem(String restaurantId, FoodItem foodItem, int quantity) {
        if (!foodItem.isAvailable()) throw new IllegalArgumentException("Food item is unavailable");
        if (this.restaurantId != null && !this.restaurantId.equals(restaurantId)) {
            throw new IllegalArgumentException("A cart can contain items from only one restaurant");
        }
        this.restaurantId = restaurantId;
        CartItem current = items.get(foodItem.getId());
        if (current == null) {
            items.put(foodItem.getId(), new CartItem(foodItem,quantity));
        } else {
            current.increaseQuantity(quantity);
        }

    }

    //remove item
    public synchronized void removeItem(String itemId) {
        items.remove(itemId);
        if (items.isEmpty()) restaurantId = null;
/*        Why do we reset the restaurant ID?
                Because when all items are removed, the cart should be available for another restaurant.*/
    }

    //calculate total
    public synchronized BigDecimal getTotal() {
        return items.values().stream()
                .map(CartItem::subTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    //clear
    public synchronized void clear() {
        items.clear();
        restaurantId = null;
    }

    public boolean isEmpty() {
        return items.isEmpty();

    }
}
