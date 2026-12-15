package AirlineReservationSystem.domain;

import java.util.List;

public class Aircraft {
    private final String aircraftId;
    private final String model;
    private final List<Seat> seats;

    public Aircraft(String aircraftId, String model, List<Seat> seats) {
        this.aircraftId = aircraftId;
        this.model = model;
        this.seats = seats;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public String getModel() {
        return model;
    }

    public List<Seat> getSeats() {
        return seats;
    }
}
