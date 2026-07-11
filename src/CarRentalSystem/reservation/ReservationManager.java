package CarRentalSystem.reservation;

import CarRentalSystem.User;
import CarRentalSystem.product.VehicleInventoryManager;

import java.time.LocalDate;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/*The ReservationManager class is the service layer of your Car Rental System.
It coordinates between the VehicleInventoryManager and the ReservationRepository
to manage the complete reservation lifecycle.*/
/*           User
            │
                    ▼
     ReservationManager
      │           │
              ▼           ▼
VehicleInventory  ReservationRepository
      │
              ▼
         Vehicles*/
public class ReservationManager {

/*    This object manages vehicle availability.
    Whenever a reservation is created, it asks the inventory:
            "Is this vehicle available?"
    Whenever a reservation is cancelled, it tells the inventory:
            "Release this vehicle."*/
    private VehicleInventoryManager vehicleInventoryManager;
    //Stores all reservations.
    private ReservationRepository reservationRepository;

  /*  Thread A
    20000
            ↓
    Thread B
     20001
        ↓
    Thread C
     20002*/
    private final AtomicInteger reservationIdGenerator = new AtomicInteger(20000);

    public ReservationManager(VehicleInventoryManager vehicleInventoryManager) {
        this.vehicleInventoryManager = vehicleInventoryManager;
        this.reservationRepository = new ReservationRepository();
        this.vehicleInventoryManager.setReservationRepository(reservationRepository);
    }

    //get reservation
    public Optional<Reservation> findById(int reservationId) {
        return reservationRepository.findById(reservationId);
    }

    //create reservation
    public Reservation createReservation(int vehicleId, User user, LocalDate from,
                                         LocalDate to, ReservationType reservationType) {
        int reservationId = reservationIdGenerator.getAndIncrement();

        boolean reserved = vehicleInventoryManager.reserve(vehicleId, reservationId, from, to);

        if (!reserved) {
            throw new RuntimeException("Vehicle not available for selected dates");
        }

        Reservation reservation = new Reservation(reservationId, vehicleId, user.getUserId(), from, to, reservationType);
        reservationRepository.save(reservation);
        return reservation;

    }

    //cancel
    public void cancelReservation(int reservationId) {
        Optional<Reservation> id = reservationRepository.findById(reservationId);
        if (id.isEmpty()) {
            throw new RuntimeException("Reservation not found");
        }
        Reservation r = id.get();
        r.setReservationStatus(ReservationStatus.CANCELLED);

        vehicleInventoryManager.release(r.getVehicleId(), r.getReservationId());
        reservationRepository.remove(reservationId);
    }

    //start trip
    public void startTrip(int reservationId) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        r.setReservationStatus(ReservationStatus.IN_USE);
    }

    //submit vehicle
    public void submitVehicle(int reservationId) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        r.setReservationStatus(ReservationStatus.COMPLETED);

        vehicleInventoryManager.release(r.getVehicleId(), r.getReservationId());
    }

    //remove reservation
    public void remove(int reservationId) {
        reservationRepository.remove(reservationId);
    }
}
