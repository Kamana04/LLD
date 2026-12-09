package LibraryManagementSystem;

import LibraryManagementSystem.domain.*;
import LibraryManagementSystem.service.Library;

import java.util.List;

public class LibraryManagementDemo {
    public static void main(String[] args) {

        Library library = new Library();

        Author author = new Author("AI", "Robert martin");

        Book book = new Book(List.of(author), "Programming", "ISBN101", "Clean code");

        //Add book
        library.addBook(book);

        //Add physical copies
        library.addBookCopy(new BookCopy("B001", book));
        library.addBookCopy(new BookCopy("B002", book));

        //Register member
        Member member = new Member("M101","Kamana");
        library.registerMember(member);

        //Issue book
        Loan loan = library.issueBook("M101", "ISBN101");

        System.out.println("Book issued successfully");
        System.out.println("Loan ID: "+loan.getLoanId());
        System.out.println("Due date: "+loan.getDueDate());

        //Return book
        double fine = library.returnBook(loan.getLoanId());
        System.out.println("Book returned successfully");
        System.out.println("fine: "+fine);
    }
}
