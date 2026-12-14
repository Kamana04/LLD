package BlinkinDesign.strategy;

import BlinkinDesign.domain.DeliveryPartner;

import java.util.List;

public class FirstAvailablePartnerStrategy implements DeliveryAssignStrategy{
    @Override
    public DeliveryPartner assign(List<DeliveryPartner> partners) {
        for (DeliveryPartner partner : partners) {
            if (partner.isAvailable()) {
                partner.setAvailable(false);
                return partner;
            }
        }
        return null;
    }
}
