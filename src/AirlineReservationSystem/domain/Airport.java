package AirlineReservationSystem.domain;

public class Airport {

    private final String code;
    private final String name;
    private final String city;

    public Airport(String city, String code, String name) {
        this.city = city;
        this.code = code;
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
