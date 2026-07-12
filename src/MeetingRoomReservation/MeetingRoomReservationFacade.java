package MeetingRoomReservation;

import MeetingRoomReservation.domain.Booking;
import MeetingRoomReservation.domain.Employee;
import MeetingRoomReservation.domain.MeetingRoom;
import MeetingRoomReservation.domain.TimeSlot;
import MeetingRoomReservation.service.BookingService;
import MeetingRoomReservation.service.EmployeeService;
import MeetingRoomReservation.service.MeetingRoomService;

import java.time.LocalDateTime;
import java.util.List;

public class MeetingRoomReservationFacade {

    //book room
    //get available rooms
    //cancel booking
    //list bookings for room
    //list bookings for employee
    //add room
    //add employee

    private final BookingService bookingService;
    private final MeetingRoomService meetingRoomService;
    private final EmployeeService employeeService;

    public MeetingRoomReservationFacade(BookingService bookingService, MeetingRoomService meetingRoomService, EmployeeService employeeService) {
        this.bookingService = bookingService;
        this.meetingRoomService = meetingRoomService;
        this.employeeService = employeeService;
    }

    public Booking bookRoom(String roomId, String employeeId, LocalDateTime startTime, LocalDateTime endTime) {
        // Validate inputs
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be null or empty");
        }
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room ID cannot be null or empty");
        }
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Start time and end time cannot be null");
        }
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        // Validate entities exist
        if (employeeService.getEmployee(employeeId) == null) {
            throw new IllegalArgumentException("Employee not found: " + employeeId);
        }
        if (meetingRoomService.getRoom(roomId) == null) {
            throw new IllegalArgumentException("Room not found: " + roomId);
        }

        TimeSlot requestedTimeSlot = new TimeSlot(startTime, endTime);
        if (!meetingRoomService.isRoomAvailable(roomId, requestedTimeSlot)) {
            return null;
        }

        //create booking
        Booking booking = new Booking(employeeId, roomId, requestedTimeSlot);
        return bookingService.createBooking(booking);
    }

    public List<MeetingRoom> getAvailableRooms(LocalDateTime startTime, LocalDateTime endTime) {
        return meetingRoomService.getAvailableRooms(startTime, endTime);
    }

    boolean cancelBooking(String bookingId) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID cannot be null or empty");
        }

        Booking booking = bookingService.getBooking(bookingId);
        if (booking == null) {
            return false;
        }
        return bookingService.cancelBooking(bookingId);
    }

    List<Booking> listBookingsForRoom(String roomId) {
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room ID cannot be null or empty");
        }
        return bookingService.getBookingsForRoom(roomId);
    }

    List<Booking> listBookingsForEmployee(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be null or empty");
        }
        return bookingService.getBookingsForEmployee(employeeId);
    }

    void addRoom(MeetingRoom room) {
        meetingRoomService.addRoom(room);
    }

    void addEmployee(Employee employee) {
        employeeService.addEmployee(employee);
    }
}
