package BlinkinDesign.strategy;

import BlinkinDesign.domain.DeliveryPartner;

import java.util.List;

public interface DeliveryAssignStrategy {
    DeliveryPartner assign(List<DeliveryPartner> partners);
}
