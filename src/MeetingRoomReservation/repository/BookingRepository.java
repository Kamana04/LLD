package MeetingRoomReservation.repository;

import MeetingRoomReservation.domain.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {

    Booking save(Booking booking);

    Optional<Booking> findById(String bookingId);

    List<Booking> findByRoomId(String roomId);

    List<Booking> findByEmployeeId(String employeeId);

    Booking update(Booking booking);
}
