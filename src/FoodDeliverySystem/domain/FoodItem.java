package FoodDeliverySystem.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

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

    public synchronized void setPrice(BigDecimal price) {
        if (price == null || price.signum() < 0) throw new IllegalArgumentException("Invalid price");
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

   public synchronized boolean reserve(int quantity) {
        if (quantity <= 0 || !isAvailable() || stock < quantity) return false;
        stock = stock - quantity;
        if (stock == 0) available = false;
        return true;
   }

    public synchronized void release(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
        stock = stock + quantity;
         available = true;

    }
}
