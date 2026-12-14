package BlinkinDesign.domain;

import java.util.UUID;

public class Delivery {

    private final String id;
    private final Order order;
    private final DeliveryPartner deliveryPartner;

    public Delivery(DeliveryPartner deliveryPartner, Order order) {
        this.deliveryPartner = deliveryPartner;
        this.id = UUID.randomUUID().toString();
        this.order = order;
    }

    public String getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }
}
