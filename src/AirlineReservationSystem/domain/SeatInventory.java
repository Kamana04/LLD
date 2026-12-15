package AirlineReservationSystem.domain;

import AirlineReservationSystem.enums.SeatStatus;

public class SeatInventory {

    private final String flightInstanceId;
    private final String seatNumber;
    private SeatStatus status;
    private String bookingId;

    public SeatInventory(String flightInstanceId, String seatNumber) {
        this.flightInstanceId = flightInstanceId;
        this.seatNumber = seatNumber;
        this.status = SeatStatus.AVAILABLE;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getFlightInstanceId() {
        return flightInstanceId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatStatus getStatus() {
        return status;
    }

    //lock
    public synchronized boolean lock(String bookingId) {
        if (status != SeatStatus.AVAILABLE) return false;
        this.status = SeatStatus.LOCKED;
        return true;
    }

    //confirm
    public synchronized void confirm() {
        if (status != SeatStatus.LOCKED) {
            throw new IllegalStateException("Seat is not locked");
        }
        this.status = SeatStatus.BOOKED;
    }

    //release
    public synchronized void release(){
        this.status = SeatStatus.AVAILABLE;
        this.bookingId = null;
    }
}
