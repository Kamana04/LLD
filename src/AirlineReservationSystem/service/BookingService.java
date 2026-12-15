package AirlineReservationSystem.service;

import AirlineReservationSystem.enums.SeatStatus;
import AirlineReservationSystem.domain.Booking;
import AirlineReservationSystem.domain.FlightInstance;
import AirlineReservationSystem.domain.Passenger;
import AirlineReservationSystem.domain.SeatInventory;
import AirlineReservationSystem.strategy.PaymentStrategy;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BookingService {

    private final PaymentService paymentService;

    public BookingService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public Booking bookFlight(FlightInstance flight, List<Passenger> passengers,
                              List<SeatInventory> seats, BigDecimal amount,
                              PaymentStrategy paymentStrategy) {
        // Validate passenger and seat count
        if (passengers == null || passengers.isEmpty()
        ||passengers.size()!= seats.size()) {
            throw new IllegalArgumentException("Passenger and seat count must match");
        }

        String bookingId = UUID.randomUUID().toString();
        String pnr = UUID.randomUUID().toString().substring(0,0).toUpperCase();

        //2. Lock all selected seats
        for (SeatInventory seat : seats) {
            boolean locked = seat.lock(bookingId);

            if (!locked) {
                //Release seats already locked by this booking
                seats.stream()
                        .filter(s -> s.getStatus() == SeatStatus.LOCKED)
                        .filter(b -> bookingId.equals(b.getBookingId()))
                        .forEach(SeatInventory::release);

                throw new RuntimeException("One or more seats are unavailable");
            }
        }

        //3. Create pending bookings
        Booking booking = new Booking(bookingId, pnr, flight, passengers
                ,seats.stream().map(SeatInventory::getSeatNumber).toList(), amount);

        //4. Process payment
        boolean paymentSuccessful = paymentService.processPayment(amount, paymentStrategy);

        //5.Confirm or release seats
        if (paymentSuccessful) {
            seats.forEach(SeatInventory::confirm);
            booking.confirm();

            System.out.println(
                    "Booking confirmed. PNR: " + pnr
            );
            return booking;
        }


        seats.forEach(SeatInventory::release);
        throw new RuntimeException("Payment failed");
    }

}
