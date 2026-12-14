package BlinkinDesign.service;

import BlinkinDesign.domain.Delivery;
import BlinkinDesign.domain.Order;
import BlinkinDesign.strategy.DeliveryAssignStrategy;
import BlinkinDesign.domain.DeliveryPartner;

import java.util.List;

public class DeliveryService {

    private final List<DeliveryPartner> partners;
    private final DeliveryAssignStrategy deliveryAssignStrategy;

    public DeliveryService(DeliveryAssignStrategy deliveryAssignStrategy, List<DeliveryPartner> partners) {
        this.deliveryAssignStrategy = deliveryAssignStrategy;
        this.partners = partners;
    }

    public Delivery assignDelivery(Order order) {
        DeliveryPartner partner = deliveryAssignStrategy.assign(partners);

        if (partner == null) {
            throw new IllegalArgumentException("No delivery partner found");
        }
        return new Delivery(partner,order);
    }
}
