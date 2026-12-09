package LibraryManagementSystem.service;

import LibraryManagementSystem.domain.BookCopy;
import LibraryManagementSystem.domain.Loan;
import LibraryManagementSystem.domain.Member;
import LibraryManagementSystem.enums.BookStatus;
import LibraryManagementSystem.enums.LoanStatus;
import LibraryManagementSystem.repo.BookRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class LoanService {

    private final BookRepository bookRepository;
    private final FinePolicy finePolicy;

    public LoanService(BookRepository bookRepository, FinePolicy finePolicy) {
        this.bookRepository = bookRepository;
        this.finePolicy = finePolicy;
    }

    private final Map<String, Loan> loans = new ConcurrentHashMap<>();

    private final Map<String, List<Loan>> memberLoans = new ConcurrentHashMap<>();

    //issue book
    public synchronized Loan issueBook(Member member, String isbn) {
        if (member.getUnpaidFines() > 0) {
            throw new IllegalArgumentException("Please pay outstanding fine first");
        }

        List<Loan> activeLoans = memberLoans.
                getOrDefault(member.getMemberId(), new ArrayList<>());

        long activeCount = activeLoans.stream()
                .filter(l -> l.getLoanStatus() == LoanStatus.ACTIVE
                        || l.getLoanStatus() == LoanStatus.OVERDUE).count();

        if (activeCount >= member.getMaxBooksAllowed()) {
            throw new IllegalArgumentException("Maximum borrowing limit reached");
        }

        List<BookCopy> copies = bookRepository.findCopiesByIsbn(isbn);

        BookCopy availableCopy = copies.stream()
                .filter(c -> c.getStatus() == BookStatus.AVAILABLE)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No available copies"));

        if (!availableCopy.issue()) {
            throw new IllegalArgumentException("Book is no longer available");
        }

        String loanId = UUID.randomUUID().toString();

        Loan loan = new Loan(availableCopy, loanId, member);
        loans.put(loanId,loan);

        memberLoans.computeIfAbsent(member.getMemberId(), k -> new ArrayList<>()).add(loan);

        return loan;
    }
    //return book
    public synchronized double returnBook(String loanId) {
        Loan loan = loans.get(loanId);

        if (loan == null) {
            throw new IllegalArgumentException("Loan not found");
        }
        if (loan.getLoanStatus() == LoanStatus.RETURNED) {
            throw new IllegalArgumentException("Book already returned");
        }

        long overdueDays = Math.max
                (0, ChronoUnit.DAYS.between(loan.getDueDate(), LocalDate.now()));

        double fine = finePolicy.calculateFine(overdueDays);
        loan.markRetured();
        loan.getBookCopy().markAvailable();

        if (fine > 0) {
            loan.getMember().addFine(fine);
        }
        return fine;
    }
}
