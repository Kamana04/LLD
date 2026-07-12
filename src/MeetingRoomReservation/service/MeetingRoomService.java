package MeetingRoomReservation.service;

import MeetingRoomReservation.domain.MeetingRoom;
import MeetingRoomReservation.domain.TimeSlot;

import java.time.LocalDateTime;
import java.util.List;

public interface MeetingRoomService {

    void addRoom(MeetingRoom room);

    MeetingRoom getRoom(String roomId);

    List<MeetingRoom> getAvailableRooms(LocalDateTime startTime, LocalDateTime endTime);

    boolean isRoomAvailable(String roomId, TimeSlot timeSlot);
}
