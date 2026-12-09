package LibraryManagementSystem.domain;

import LibraryManagementSystem.enums.BookStatus;

//Represents an individual physical copy.
public class BookCopy {
    private final String barCode;
    private final Book book;
    private BookStatus status;

    public BookCopy(String barCode, Book book) {
        this.barCode = barCode;
        this.book = book;
        this.status = BookStatus.AVAILABLE;
    }

    public synchronized BookStatus getStatus() {
        return status;
    }


    public Book getBook() {
        return book;
    }


    public String getBarCode() {
        return barCode;
    }

    //issue book
    public synchronized boolean issue() {
        if (status != BookStatus.AVAILABLE) return false;
        return true;
    }
    //mark book available
    public synchronized void markAvailable() {
        status = BookStatus.AVAILABLE;

    }
    //mark book reserved
    public synchronized void markReserved() {
        status = BookStatus.RESERVED;

    }
}
