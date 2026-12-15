package AirlineReservationSystem.domain;

import java.time.LocalDateTime;

public class FlightInstance {

    private final String instanceId;
    private final Flight flight;
    private final LocalDateTime departure;
    private final LocalDateTime arrival;
    private final Airport source;
    private final Airport destination;

    public FlightInstance(String instanceId,Flight flight,Airport source, Airport destination,
                          LocalDateTime departure,LocalDateTime arrival
                          ) {
        this.arrival = arrival;
        this.instanceId = instanceId;
        this.flight = flight;
        this.departure = departure;
        this.source = source;
        this.destination = destination;
    }

    public LocalDateTime getArrival() {
        return arrival;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public Airport getDestination() {
        return destination;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public Airport getSource() {
        return source;
    }
}
