package FoodDeliverySystem.domain;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final String customerId;

    private final Map<String, CartItem> items = new HashMap<>();

    private String restaurantId;

    public Cart(String customerId) {
        this.customerId = customerId;
    }

    // add item

    //remove item

    //calculate total

    //clear
}
