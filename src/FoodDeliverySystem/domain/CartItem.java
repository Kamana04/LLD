package FoodDeliverySystem.domain;

import java.math.BigDecimal;

public class CartItem {

    private final FoodItem foodItem;
    private int quantity;

    public CartItem(FoodItem foodItem, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        this.foodItem = foodItem;
        this.quantity = quantity;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    //get subtotal
    public BigDecimal subTotal() {
        return foodItem.getPrice().multiply(BigDecimal.valueOf(quantity));
    }

    // increase quantity
    public void increaseQuantity(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Quantity must be positive");
        quantity = quantity+amount;
    }
}
