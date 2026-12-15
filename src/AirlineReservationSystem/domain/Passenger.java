package AirlineReservationSystem.domain;

public class Passenger {

    private final String passengerId;
    private final String name;
    private final int age;

    public Passenger(String passengerId,String name,int age) {
        this.age = age;
        this.passengerId = passengerId;
        this.name = name;
    }
}
