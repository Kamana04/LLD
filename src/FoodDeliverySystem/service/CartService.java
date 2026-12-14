package FoodDeliverySystem.service;

import FoodDeliverySystem.domain.Customer;
import FoodDeliverySystem.domain.FoodItem;
import FoodDeliverySystem.domain.Restaurant;

public class CartService {
    public void addItem(Customer customer, Restaurant restaurant, String itemId, int quantity) {
        FoodItem item = restaurant.getMenu()
                .findItem(itemId).orElseThrow(() -> new IllegalArgumentException("Menu item not found"));
        customer.getCart().addItem(restaurant.getId(), item, quantity);
    }

    public void removeItem(Customer customer, String itemId) {
        customer.getCart().removeItem(itemId);
    }
}
