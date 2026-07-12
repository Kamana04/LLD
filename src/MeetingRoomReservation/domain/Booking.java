package MeetingRoomReservation.domain;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public class Booking {
    private static final AtomicLong bookingIdGenerator = new AtomicLong(0);

    private final String bookingId;
    private final String employeeId;
    private final String roomId;
    private final TimeSlot timeSlot;
    private final LocalDateTime createdAt;
    private volatile BookingStatus bookingStatus;

    public Booking(String employeeId, String roomId, TimeSlot timeSlot) {
        this.bookingId = "BK-" + bookingIdGenerator.incrementAndGet();
        this.employeeId = employeeId;
        this.roomId = roomId;
        this.timeSlot = timeSlot;
        this.createdAt = LocalDateTime.now();
        this.bookingStatus = BookingStatus.ACTIVE;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getRoomId() {
        return roomId;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", roomId='" + roomId + '\'' +
                ", timeSlot=" + timeSlot +
                ", createdAt=" + createdAt +
                ", bookingStatus=" + bookingStatus +
                '}';
    }

    public boolean isActive() {
        return false;
    }
    public boolean isCancelled() {
        return false;

    }

    public boolean overlaps(TimeSlot timeSlot) {
        return false;

    }
}
