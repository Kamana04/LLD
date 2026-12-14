package FoodDeliverySystem.domain;

import FoodDeliverySystem.enums.DeliveryStatus;

public class Delivery {

    private final String id;
    private final String orderId;
    private final DeliveryPartner deliveryPartner;
    private DeliveryStatus status;

    public Delivery(DeliveryPartner deliveryPartner, String id, String orderId) {
        this.deliveryPartner = deliveryPartner;
        this.id = id;
        this.orderId = orderId;
        this.status = DeliveryStatus.ASSIGNED;
    }

    public DeliveryPartner getDeliveryPartner() {
        return deliveryPartner;
    }

    public String getId() {
        return id;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }
}
