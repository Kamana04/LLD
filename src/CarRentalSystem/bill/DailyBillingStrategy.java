package CarRentalSystem.bill;

import CarRentalSystem.product.Vehicle;
import CarRentalSystem.product.VehicleInventoryManager;
import CarRentalSystem.reservation.Reservation;

import java.time.temporal.ChronoUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class DailyBillingStrategy implements BillingStrategy {

    VehicleInventoryManager vehicleInventoryManager;

    private final AtomicInteger billGenearator = new AtomicInteger(5000);

    public DailyBillingStrategy(VehicleInventoryManager vehicleInventoryManager) {
        this.vehicleInventoryManager = vehicleInventoryManager;
    }

    @Override
    public Bill generateBill(Reservation reservation) {
        long days = ChronoUnit.DAYS.between(reservation.getDateBookedFrom(), reservation.getDateBookedTo()) + 1;

        Vehicle vehicle = vehicleInventoryManager.getVehicle(reservation.getVehicleId()).get();
        double dailyRentalCost = vehicle.getDailyRentalCost();

        double totalBill = days * dailyRentalCost;

        return new Bill(billGenearator.getAndIncrement(), reservation.getReservationId(), totalBill);
    }
}
