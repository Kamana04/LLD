package concertbooking;

import java.util.List;

public class Booking {
    private String bookingId;
    private List<Seat> bookedSeats;
    private BookingStatus bookingStatus;

    public Booking(BookingStatus bookingStatus, String bookingId, List<Seat> bookedSeats) {
        this.bookingStatus = bookingStatus;
        this.bookingId = bookingId;
        this.bookedSeats = bookedSeats;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public List<Seat> getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(List<Seat> bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
    public void confirm() {
        this.bookingStatus = BookingStatus.CONFIRMED;
    }
}
