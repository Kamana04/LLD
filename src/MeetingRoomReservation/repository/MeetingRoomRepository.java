package MeetingRoomReservation.repository;

import MeetingRoomReservation.domain.MeetingRoom;

import java.util.List;
import java.util.Optional;

public interface MeetingRoomRepository {

     MeetingRoom save(MeetingRoom meetingRoom);

     Optional<MeetingRoom> findById(String roomId);

     List<MeetingRoom> findAll();
}
