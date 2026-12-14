package FoodDeliverySystem.service;

import FoodDeliverySystem.domain.Restaurant;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class RestaurantService {

    private final Map<String, Restaurant> restaurantMap = new ConcurrentHashMap<>();

    public void register(Restaurant restaurant) {
        restaurantMap.put(restaurant.getId(), restaurant);
    }

    public Optional<Restaurant> findById(String id) {
        return Optional.ofNullable(restaurantMap.get(id));

    }

    public List<Restaurant> findAll() {
        return List.copyOf(restaurantMap.values());
    }
}
