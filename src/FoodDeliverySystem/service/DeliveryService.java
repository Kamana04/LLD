package FoodDeliverySystem.service;

import FoodDeliverySystem.domain.Delivery;
import FoodDeliverySystem.domain.DeliveryPartner;
import FoodDeliverySystem.enums.DeliveryStatus;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class DeliveryService {

    private final List<DeliveryPartner> partners = new ArrayList<>();
    private final Map<String, Delivery> deliveryMap = new ConcurrentHashMap<>();

    //register partner
    public synchronized void registerPartner(DeliveryPartner deliveryPartner) {
        partners.add(deliveryPartner);

    }

    public Delivery assign(String orderId) {
        for (DeliveryPartner partner : partners) {
            if (partner.reserve()) {
                Delivery delivery = new Delivery(partner, UUID.randomUUID().toString(), orderId);
                deliveryMap.put(orderId, delivery);
                return delivery;
            }
        }

        throw new IllegalStateException("No delivery partner available");

    }

    public void complete(String orderId) {
        Delivery delivery = Optional.ofNullable(deliveryMap.get(orderId)).orElseThrow(() -> new IllegalArgumentException("Delivery not founs"));
        delivery.getDeliveryPartner().release();
        delivery.setStatus(DeliveryStatus.DELIVERED);

    }
}
