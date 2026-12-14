package BlinkinDesign.domain;

public class DarkStore {

    private final String id;
    private final String name;
    private final String location;
    private final Inventory inventory;

    public DarkStore(String id, String name, String location, Inventory inventory) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.inventory = inventory;
    }

    public String getId() {
        return id;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public String getName() {
        return name;
    }
}
