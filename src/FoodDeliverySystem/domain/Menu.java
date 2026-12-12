package FoodDeliverySystem.domain;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Menu {

    private final Map<String,FoodItem> items = new LinkedHashMap<>();

    // add item
    public synchronized void addItem(FoodItem item) {
        items.put(item.getId(), item);
    }
    // find item
    public synchronized Optional<FoodItem> findItem(String id) {
        return Optional.ofNullable(items.get(id));
    }
    //getItems
    public synchronized List<FoodItem> getItems() {
        return List.copyOf(items.values());
    }
}
