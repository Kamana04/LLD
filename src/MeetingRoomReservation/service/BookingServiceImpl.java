package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.Booking;
import MeetingRoomReservation.domain.BookingStatus;
import MeetingRoomReservation.repository.BookingRepository;

import java.util.Comparator;
import java.util.List;

public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking createBooking(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking can not be null");
        }
        bookingRepository.save(booking);
        return booking;
    }

    @Override
    public boolean cancelBooking(String bookingId) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be null or empty");
        }
        return bookingRepository.findById(bookingId).map(booking -> {
            if (booking.isActive()) {
                booking.setBookingStatus(BookingStatus.CANCELLED);
                bookingRepository.update(booking);
                return true;
            }
            return false;
        })
                .orElse(false);
    }

    @Override
    public Booking getBooking(String bookingId) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking id can not be null or empty");
        }
        return bookingRepository.findById(bookingId).orElse(null);
    }

    @Override
    public List<Booking> getBookingsForRoom(String roomId) {
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room ID cannot be null or empty");
        }
        return bookingRepository.findByRoomId(roomId).stream()
                .sorted(Comparator.comparing(b -> b.getTimeSlot().getStartTime())).toList();
    }

    @Override
    public List<Booking> getBookingsForEmployee(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be null or empty");
        }
        return bookingRepository.findByEmployeeId(employeeId).stream()
                .sorted(Comparator.comparing(b -> b.getTimeSlot().getStartTime())).toList();
    }


}
