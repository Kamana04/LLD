package BlinkinDesign.domain;

public class InventoryItem {

    private final Product product;
    private int availableQuantity;
    private int reservedQuantity;

    public InventoryItem(Product product, int quantity) {
        this.product = product;
        this.availableQuantity = quantity;
        this.reservedQuantity = 0;
    }

    public InventoryItem(Product product, int availableQuantity, int reservedQuantity) {
        this.product = product;
        this.availableQuantity = availableQuantity;
        this.reservedQuantity = reservedQuantity;
    }

    // reserve inventory
    public synchronized boolean reserve(int quantity) {
        if (quantity <= 0 || availableQuantity < quantity) {
            return false;
        }
        availableQuantity = availableQuantity - quantity;
        reservedQuantity = reservedQuantity + quantity;

        return true;
    }

    //release inventory
    public synchronized void release(int quantity) {
        if (quantity <= 0 || reservedQuantity < quantity) {
            throw new IllegalArgumentException("Invalid release");
        }

        reservedQuantity = reservedQuantity - quantity;
        availableQuantity = availableQuantity + quantity;

    }

    //confirm reservation
    public synchronized void confirmReservation(int quantity) {
        if (quantity <= 0 || reservedQuantity < quantity) {
            throw new IllegalArgumentException("Invalid confirmation");
        }

        reservedQuantity = reservedQuantity - quantity;
    }

}
