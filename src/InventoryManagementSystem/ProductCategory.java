package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class ProductCategory {
    int categoryId;
    String categoryName;
    List<Product> productList = new ArrayList<>();
    double price;

    //add product
    public void addProduct(Product product) {
        productList.add(product);
    }

    //remove products
    public void removeProducts(int count) {
        for (int i = 1; i <= count; i++) {
            productList.remove(0);
        }
    }

    //get products
    public List<Product> getProducts() {
        return productList;
    }

}
