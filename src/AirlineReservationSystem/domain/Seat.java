package AirlineReservationSystem.domain;

import AirlineReservationSystem.enums.SeatClass;

public class Seat {

    private final String seatNumber;
    private final SeatClass seatClass;

    public Seat(String seatNumber,SeatClass seatClass) {
        this.seatClass = seatClass;
        this.seatNumber = seatNumber;
    }

    public SeatClass getSeatClass() {
        return seatClass;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
}
