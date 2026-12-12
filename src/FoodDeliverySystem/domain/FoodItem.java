package FoodDeliverySystem.domain;

import java.math.BigDecimal;

public class FoodItem {

    private final String id;
    private final String name;
    private BigDecimal price;
    private int stock;
    private boolean available;

    public FoodItem(BigDecimal price, String id, String name, int stock) {
        this.price = price;
        this.id = id;
        this.name = name;
        this.available= true;
        if (stock < 0) throw new IllegalArgumentException("Stock cannot be negative");
        this.stock = stock;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // update price
}
