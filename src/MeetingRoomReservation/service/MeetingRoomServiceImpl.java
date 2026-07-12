package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.Booking;
import MeetingRoomReservation.domain.MeetingRoom;
import MeetingRoomReservation.domain.TimeSlot;
import MeetingRoomReservation.repository.BookingRepository;
import MeetingRoomReservation.repository.MeetingRoomRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MeetingRoomServiceImpl implements MeetingRoomService {

    private final MeetingRoomRepository meetingRoomRepository;
    private final BookingRepository bookingRepository;

    public MeetingRoomServiceImpl(MeetingRoomRepository meetingRoomRepository, BookingRepository bookingRepository) {
        this.meetingRoomRepository = meetingRoomRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public void addRoom(MeetingRoom room) {
        if (room == null) {
            throw new IllegalArgumentException("room can not be null");
        }
        meetingRoomRepository.save(room);
        // Initialize lock for the room

    }

    @Override
    public MeetingRoom getRoom(String roomId) {
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room id can not be null or empty");
        }
        return meetingRoomRepository.findById(roomId).orElse(null);
    }

    @Override
    public List<MeetingRoom> getAvailableRooms(LocalDateTime startTime, LocalDateTime endTime) {
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Start time and end time cannot be null");
        }
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        TimeSlot requestedTimeSlot = new TimeSlot(startTime, endTime);
        List<MeetingRoom> availableRooms = new ArrayList<>();

        for (MeetingRoom room : meetingRoomRepository.findAll()) {

            if(isRoomAvailable(room.getRoomId(), requestedTimeSlot)) {
                availableRooms.add(room);
            }

        }
        return availableRooms;
    }

    @Override
    public boolean isRoomAvailable(String roomId, TimeSlot timeSlot) {
        if (roomId == null || roomId.trim().isEmpty()) {
            throw new IllegalArgumentException("Room ID cannot be null or empty");
        }
        if (timeSlot == null) {
            throw new IllegalArgumentException("Time slot cannot be null");
        }

        List<Booking> roomBookings = bookingRepository.findByRoomId(roomId);
        if (roomBookings == null || roomBookings.isEmpty()) {
            return true;
        }
        //check for overlap with active bookings
        for (Booking booking : roomBookings) {
            if (booking.overlaps(timeSlot)) {
                return false;
            }
        }

        return true;
    }
    /**
     * Gets the lock for a specific room.
     * Used by the facade for thread-safe booking operations.
     *
     * @param roomId The room ID
     * @return The lock for the room
     */
}
