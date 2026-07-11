package CarRentalSystem.payment;

import CarRentalSystem.bill.Bill;

public interface PaymentStrategy {
    Payment processPayment(Bill bill, double paymentAmount);
}
