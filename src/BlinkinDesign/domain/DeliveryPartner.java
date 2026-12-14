package BlinkinDesign.domain;

public class DeliveryPartner {

    private final String id;
    private final String name;
    private boolean available;

    public DeliveryPartner(String id, String name) {
        this.available = true;
        this.id = id;
        this.name = name;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
