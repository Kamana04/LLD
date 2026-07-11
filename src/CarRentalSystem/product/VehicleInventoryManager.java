package CarRentalSystem.product;

import CarRentalSystem.reservation.Reservation;
import CarRentalSystem.reservation.ReservationRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;

public class VehicleInventoryManager {

    //stores all vehicles
  /*  vehicleId  -> Vehicle Object

      101 -> BMW
      102 -> Audi
      103 -> Tesla*/

   /* Why ConcurrentHashMap?

    Because many users may search or book vehicles at the same time.

    It is thread-safe.*/
    private final ConcurrentMap<Integer, Vehicle> vehicles = new ConcurrentHashMap<>();

    //Each vehicle has its own lock
  /*  This means

    Booking BMW won't block booking Audi.
    Only operations on the same vehicle are synchronized.

    This improves concurrency.*/
    private final ConcurrentMap<Integer, ReentrantLock> vehicleLocks = new ConcurrentHashMap<>();

    // vehicleId → list of reservation IDs (metadata index)
   /* 101 -> [1,4,9]
            102 -> [2]
            103 -> []*/
    private final ConcurrentMap<Integer, List<Integer>> vehicleBookingIds = new ConcurrentHashMap<>();

    private ReservationRepository reservationRepository;

/*    addVehicle(BMW)

      vehicles

      101 -> BMW*/
    public void addVehicle(Vehicle vehicle) {
        vehicles.put(vehicle.getVehicleId(), vehicle);
    }

    public Optional<Vehicle> getVehicle(int vehicleId) {
        return Optional.ofNullable(vehicles.get(vehicleId));
    }

   /* Suppose vehicle 101 is booked for the first time.

    No lock exists.
        Creates
    101 -> Lock
    Next booking uses the same lock.*/
    private ReentrantLock lockForVehicle(int vehicleId) {
        vehicleLocks.put(vehicleId, new ReentrantLock());
        return vehicleLocks.get(vehicleId);

    }
    public void setReservationRepository(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    //---------------Availability check------------------
    public boolean isAvailable(int vehicleId, LocalDate from, LocalDate to) {
       /* Suppose someone wants
                BMW
        20 Jun - 25 Jun*/
        
        //find vehicle
        Vehicle vehicle = vehicles.get(vehicleId);
        if (vehicle == null) return false;
        if (vehicle.getVehicleStatus() == VehicleStatus.MAINTENANCE) return false;

        //20-25 June
        DateInterval requestInterval = new DateInterval(from, to);

       /* 101
        Reservations
        1
        4
        7*/
        List<Integer> reservationIds = vehicleBookingIds.get(vehicleId);
        if (reservationIds == null || reservationIds.isEmpty()) return true;

        for (int reservationId : reservationIds) {
            Reservation reservation = reservationRepository.findById(reservationId).get();
            //18-22 June
            LocalDate bookedFrom = reservation.getDateBookedFrom();
            LocalDate bookedTill = reservation.getDateBookedTo();

            DateInterval bookedInterval = new DateInterval(bookedFrom, bookedTill);

            if (bookedInterval.overlap(requestInterval)) {
                return false;
            }
        }
        return true;

    }

    //-------------------------Atomic Booking---------------
    public boolean reserve(int vehicleId, int reservationId, LocalDate from, LocalDate to) {
        //suppose two users
        //Alice, Bob both try to reserve vehicle 101 at exactly same time
        //Without locking
       /* Alice checks available
                 ↓
        Bob checks available
                 ↓
        Both see AVAILABLE
                 ↓

        Both reserve*/ //Double booking
        ReentrantLock lock = lockForVehicle(vehicleId);
        lock.lock(); //only one thread enters
   /*     Alice
          ↓
        Checks availability
          ↓
        Books
          ↓
        Unlocks
          ↓
        Bob enters
          ↓
        Checks availability
          ↓
        Already booked
          ↓

        Returns false*/
        try {
            if (!isAvailable(vehicleId, from ,to)) {
                return false;
            }

         /*   Before
            101
                    []

            After
            101

                    [12]*/
            vehicleBookingIds.putIfAbsent(vehicleId, new ArrayList<>());
            vehicleBookingIds.get(vehicleId).add(reservationId);

            vehicles.get(vehicleId).setVehicleStatus(VehicleStatus.BOOKED);
            return true;
        }
        finally {
            lock.unlock();
        }
    }

    //----------------Atomic release---------------------
    //cancels a reservation
    public void release(int vehicleId, int reservationId) {
        ReentrantLock reentrantLock = lockForVehicle(vehicleId);
        reentrantLock.lock();

        try {
            //remove reservationid
            List<Integer> ids = vehicleBookingIds.get(vehicleId);
            if (ids != null) {
                ids.remove(Integer.valueOf(reservationId));
            }

            //if no more bookings -> available
            List<Integer> stillBooked = vehicleBookingIds.get(vehicleId);
            if (stillBooked == null || stillBooked.isEmpty()) {
                vehicles.get(vehicleId).setVehicleStatus(VehicleStatus.AVAILABLE);
            }
        } finally {
            reentrantLock.unlock();
        }

    }

    //--------------------------Search---------------------
    public List<Vehicle> getAvailableVehicles(VehicleType vehicleType, LocalDate from, LocalDate to) {
        return vehicles.values().stream().filter(v -> v.getVehicleType() == vehicleType)
                .filter(v ->isAvailable(v.getVehicleId(), from, to)).toList();
    }

}
