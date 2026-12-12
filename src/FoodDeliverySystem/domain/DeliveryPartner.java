package FoodDeliverySystem.domain;

import java.util.concurrent.atomic.AtomicBoolean;

public class DeliveryPartner extends User{

    private final AtomicBoolean available = new AtomicBoolean(true);

    public DeliveryPartner(String id, String name, String phone) {
        super(id, name, phone);
    }

    //reserve

    //release


    public AtomicBoolean getAvailable() {
        return available;
    }
}
