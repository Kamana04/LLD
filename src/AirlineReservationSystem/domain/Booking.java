package AirlineReservationSystem.domain;

import AirlineReservationSystem.enums.BookingStatus;

import java.math.BigDecimal;
import java.util.List;

public class Booking {

    private final String bookingId;
    private final String Pnr;
    private final FlightInstance flightInstance;
    private final List<Passenger> passengers;
    private final List<String> seatNumbers;
    private BookingStatus bookingStatus;
    private final BigDecimal totalAmount;

    public Booking(String bookingId, String pnr, FlightInstance flightInstance,
                   List<Passenger> passengers, List<String> seatNumbers, BigDecimal totalAmount) {
        this.bookingId = bookingId;
        Pnr = pnr;
        this.flightInstance = flightInstance;
        this.passengers = List.copyOf(passengers);
        this.seatNumbers = List.copyOf(seatNumbers);
        this.totalAmount = totalAmount;
        this.bookingStatus = BookingStatus.PENDING;
    }

    public String getBookingId() {
        return bookingId;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getPnr() {
        return Pnr;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void bookingPending() {
        this.bookingStatus = BookingStatus.PENDING;
    }

    //confirm
    public void confirm() {
        this.bookingStatus = BookingStatus.CONFIRMED;
    }

    //cancel
    public void cancel() {
        this.bookingStatus = BookingStatus.CANCELLED;
    }
}
