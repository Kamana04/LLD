package LibraryManagementSystem.domain;

import java.time.LocalDate;
import LibraryManagementSystem.enums.ReservationStatus;

//Represents a member's request for a book.
public class Reservation {

    private final String reservationId;
    private final Book book;
    private final Member member;
    private final LocalDate reservationDate;
    private ReservationStatus reservationStatus;

    public Reservation(Book book, String reservationId, Member member) {
        this.book = book;
        this.reservationId = reservationId;
        this.member = member;
        this.reservationDate = LocalDate.now();
        this.reservationStatus = ReservationStatus.WAITING;


    }
    public Book getBook() {
        return book;
    }

    //complete
    public void complete() {
        reservationStatus = ReservationStatus.COMPLETED;
    }
    //cancel
    public void cancel() {
        reservationStatus = ReservationStatus.CANCELLED;
    }
}
