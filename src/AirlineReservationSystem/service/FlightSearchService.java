package AirlineReservationSystem.service;

import AirlineReservationSystem.domain.FlightInstance;

import java.time.LocalDate;
import java.util.List;

public class FlightSearchService {
    private final List<FlightInstance> flights;

    public FlightSearchService(List<FlightInstance> flights) {
        this.flights = flights;
    }

    public List<FlightInstance> searchFlights(String src, String des, LocalDate date) {
        return flights.stream()
                .filter(f -> f.getSource().equals(src))
                .filter(f -> f.getDestination().equals(des))
                .filter(f ->f.getDeparture().toLocalDate().equals(date))
                .toList();
    }
}
