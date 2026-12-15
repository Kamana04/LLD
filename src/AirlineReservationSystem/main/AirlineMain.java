package AirlineReservationSystem.main;

import AirlineReservationSystem.domain.*;
import AirlineReservationSystem.enums.SeatClass;
import AirlineReservationSystem.service.BookingService;
import AirlineReservationSystem.service.PaymentService;
import AirlineReservationSystem.strategy.PaymentStrategy;
import AirlineReservationSystem.strategy.UpiPaymentStrategy;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class AirlineMain {
    public static void main(String[] args) {
        // 1. Create Airports
        Airport bangalore = new Airport(
                "BLR", "Kempegowda International Airport",
                "Bangalore"
        );

        Airport delhi = new Airport(
                "DEL", "Indira Gandhi International Airport",
                "Delhi"
        );

        // 2. Create Aircraft Seats
        List<Seat> aircraftSeats = Arrays.asList(
                new Seat("12A", SeatClass.ECONOMY),
                new Seat("12B", SeatClass.ECONOMY),
                new Seat("1A", SeatClass.BUSINESS),
                new Seat("1B", SeatClass.BUSINESS)
        );

        // 3. Create Aircraft
        Aircraft aircraft = new Aircraft(
                "AC101", "Airbus A320", aircraftSeats
        );

        // 4. Create Flight
        Flight flight = new Flight("AI101", aircraft);

        // 5. Create Flight Instance
        FlightInstance flightInstance = new FlightInstance(
                "FI101",
                flight,
                bangalore,
                delhi,
                LocalDateTime.of(2026, 12, 20, 10, 0),
                LocalDateTime.of(2026, 12, 20, 12, 45)
        );

        // 6. Create Seat Inventory
        SeatInventory seat12A = new SeatInventory("FI101", "12A");
        SeatInventory seat12B = new SeatInventory("FI101", "12B");

        List<SeatInventory> selectedSeats =
                Arrays.asList(seat12A, seat12B);

        // 7. Create Passengers
        Passenger passenger1 = new Passenger(
                "P1", "Rahul", 28
        );

        Passenger passenger2 = new Passenger(
                "P2", "Priya", 26
        );

        List<Passenger> passengers =
                Arrays.asList(passenger1, passenger2);

        // 8. Create Payment Service
        PaymentService paymentService = new PaymentService();

        // 9. Create Booking Service
        BookingService bookingService =
                new BookingService(paymentService);

        // 10. Select Payment Strategy
        PaymentStrategy paymentStrategy =
                new UpiPaymentStrategy();

        // 11. Book Flight
        BigDecimal amount = new BigDecimal("12000.00");

        try {

            Booking booking = bookingService.bookFlight(
                    flightInstance,
                    passengers,
                    selectedSeats,
                    amount,
                    paymentStrategy
            );

            // 12. Display Booking Details
            System.out.println("\n===== BOOKING DETAILS =====");

            System.out.println(
                    "Booking ID: " + booking.getBookingId()
            );

            System.out.println(
                    "PNR: " + booking.getPnr()
            );

            System.out.println(
                    "Flight: " +
                            flight.getFlightNumber()
            );

            System.out.println(
                    "Source: " + bangalore.getCode()
            );

            System.out.println(
                    "Destination: " + delhi.getCode()
            );

            System.out.println(
                    "Passengers: " + passengers.size()
            );

            System.out.println(
                    "Amount: " + booking.getTotalAmount()
            );

            System.out.println(
                    "Booking Status: " + booking.getBookingStatus()
            );

            System.out.println(
                    "Seat 12A: " + seat12A.getStatus()
            );

            System.out.println(
                    "Seat 12B: " + seat12B.getStatus()
            );

        } catch (Exception e) {
            System.out.println(
                    "Booking failed: " + e.getMessage()
            );
        }

    }
}
