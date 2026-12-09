package LibraryManagementSystem.repo;

import LibraryManagementSystem.domain.Book;
import LibraryManagementSystem.domain.BookCopy;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    void saveBook(Book book);
    void saveCopy(BookCopy copy);
    Optional<Book> findByIsbn(String isbn);
    List<BookCopy> findCopiesByIsbn(String isbn);
}
