package AirlineReservationSystem.domain;

public class Flight {

    private final String flightNumber;
    private final Aircraft aircraft;

    public Flight(String flightNumber,Aircraft aircraft) {
        this.aircraft = aircraft;
        this.flightNumber = flightNumber;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
}
