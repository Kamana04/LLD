package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    List<ProductCategory> productCategoryList;

    Inventory() {
        productCategoryList = new ArrayList<>();
    }

    // add new category
    public void addCategory(int categoryId, String categoryName, int price) {
        ProductCategory productCategory = new ProductCategory();
        productCategory.price = price;
        productCategory.categoryId = categoryId;
        productCategory.categoryName = categoryName;
        productCategoryList.add(productCategory);
    }

    // add product to particular category
    public void addProduct(Product product, int productCategoryId) {
        

    }
}
