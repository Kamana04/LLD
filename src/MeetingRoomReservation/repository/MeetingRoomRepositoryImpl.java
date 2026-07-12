package MeetingRoomReservation.repository;

import MeetingRoomReservation.domain.MeetingRoom;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MeetingRoomRepositoryImpl implements MeetingRoomRepository {

    private final ConcurrentMap<String,MeetingRoom> meetingRooms = new ConcurrentHashMap<>();

    @Override
    public MeetingRoom save(MeetingRoom meetingRoom) {
       if (meetingRoom == null) {
           throw new IllegalArgumentException("MeetingRoom can not be null");
       }
       meetingRooms.put(meetingRoom.getRoomId(), meetingRoom);
       return meetingRoom;
    }

    @Override
    public Optional<MeetingRoom> findById(String roomId) {
        if (roomId == null || roomId.trim().isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(meetingRooms.get(roomId));
    }

    @Override
    public List<MeetingRoom> findAll() {
        return new ArrayList<>(meetingRooms.values());
    }
}
