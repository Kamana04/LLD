package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.Booking;

import java.util.List;

public interface BookingService {

    Booking createBooking(Booking booking);

    boolean cancelBooking(String bookingId);

    Booking getBooking(String bookingId);

    List<Booking> getBookingsForRoom(String roomId);

    List<Booking> getBookingsForEmployee(String employeeId);

}
