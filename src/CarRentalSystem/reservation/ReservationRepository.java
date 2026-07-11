package CarRentalSystem.reservation;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

//repository that stores and manages all reservations in memory. It acts as the data access layer for the Car Rental System.
public class ReservationRepository {

    //Reservation ID  → Reservation Object
  /*  1  → Reservation(Alice, BMW)
    2  → Reservation(Bob, Audi)
    3  → Reservation(John, Tesla)*/
    private final Map<Integer, Reservation> reservations;

/*    Why ConcurrentHashMap?

    Imagine:

    User A creates a reservation.
    User B searches reservations.
    User C cancels a reservation.

    All at the same time.

    ConcurrentHashMap allows these operations to happen safely without corrupting the data.*/
    public ReservationRepository() {
        this.reservations = new ConcurrentHashMap<>();
    }

    //save or update reservation
    public void save(Reservation reservation) {
        reservations.put(reservation.getReservationId(), reservation);
    }

    //Lookup reservation by id
    public Optional<Reservation> findById(int reservationId) {
        return Optional.ofNullable(reservations.get(reservationId));
    }
    //delete reservation by id
    public void remove(int reservationId) {
        reservations.remove(reservationId);
    }
    //return all reservations
    public Map<Integer,Reservation> getAll() {
        return reservations;
    }
 /*   Since this method returns the actual map, callers can modify it directly. In a production application,
    it's often better to return an unmodifiable view or a copy, for example:
            return Collections.unmodifiableMap(reservations);
    or
    return new HashMap<>(reservations);

    to protect the repository's internal state.*/
}
