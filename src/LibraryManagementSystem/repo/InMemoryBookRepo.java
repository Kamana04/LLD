package LibraryManagementSystem.repo;

import LibraryManagementSystem.domain.Book;
import LibraryManagementSystem.domain.BookCopy;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookRepo implements BookRepository{

    private final Map<String,Book> books = new ConcurrentHashMap<>();

    private final Map<String, BookCopy> copies = new ConcurrentHashMap<>();

    @Override
    public void saveBook(Book book) {
        books.put(book.getIsnbn(), book);

    }

    @Override
    public void saveCopy(BookCopy copy) {
        copies.put(copy.getBarCode(), copy);

    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    @Override
    public List<BookCopy> findCopiesByIsbn(String isbn) {
        List<BookCopy> result = new ArrayList<>();

        for (BookCopy copy : copies.values()) {
            if (copy.getBook().getIsnbn().equals(isbn)) {
                result.add(copy);
            }
        }
        return result;
    }
}
