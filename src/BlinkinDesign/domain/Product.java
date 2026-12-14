package BlinkinDesign.domain;

import BlinkinDesign.enums.Category;

import java.math.BigDecimal;

public class Product {
    private String id;
    private String name;
    private Category category;
    private BigDecimal price;

    public Product(Category category, String id, String name, BigDecimal price) {
        this.category = category;
        this.id = id;
        this.name = name;
        this.price = price;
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
}
