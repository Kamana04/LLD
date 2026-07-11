package CarRentalSystem.bill;

import CarRentalSystem.reservation.Reservation;

public interface BillingStrategy {
    Bill generateBill(Reservation reservation);
}
