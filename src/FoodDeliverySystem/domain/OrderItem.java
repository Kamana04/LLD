package FoodDeliverySystem.domain;

import java.math.BigDecimal;

//An order item stores a snapshot of the food item's details.
public class OrderItem {

    private final String foodItemId;
    private final String itemName;
    private final BigDecimal price;
    private final int quantity;

    public OrderItem(String foodItemId, String itemName, BigDecimal price, int quantity) {
        this.foodItemId = foodItemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // get sub total
}
