package BlinkinDesign.domain;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private final Map<String, InventoryItem> items = new HashMap<>();

    // add product
    public void addProduct(Product product, int quantity) {
        items.put(product.getId(), new InventoryItem(product, quantity));
    }

    //reserve stock
    public synchronized boolean reserveStock(String productId, int quantity) {
        InventoryItem inventoryItem = items.get(productId);
        return inventoryItem != null && inventoryItem.reserve(quantity);

    }

    //release stock
    public synchronized void releaseStock(String productId, int quantity) {
        InventoryItem inventoryItem = items.get(productId);
        if (inventoryItem == null) {
            throw new IllegalArgumentException("Product not found");
        }

        inventoryItem.release(quantity);

    }

    //confirm stock
    public synchronized void confirmStock(String productId, int quantity) {
        InventoryItem inventoryItem = items.get(productId);

        if (inventoryItem == null) {
            throw new IllegalArgumentException("Product not found");
        }

        inventoryItem.confirmReservation(quantity);
    }
}
