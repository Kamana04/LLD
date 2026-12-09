package LibraryManagementSystem.domain;

import LibraryManagementSystem.enums.LoanStatus;

import java.time.LocalDate;

//Represents a borrowing transaction.
public class Loan {
    private final String loanId;
    private final BookCopy bookCopy;
    private final Member member;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus loanStatus;

    public Loan(BookCopy bookCopy, String loanId, Member member) {
        this.bookCopy = bookCopy;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14);
        this.loanId = loanId;
        this.loanStatus = LoanStatus.ACTIVE;
        this.member = member;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }


    public LocalDate getDueDate() {
        return dueDate;
    }


    public String getLoanId() {
        return loanId;
    }


    public LoanStatus getLoanStatus() {
        return loanStatus;
    }

    public Member getMember() {
        return member;
    }

    //mark book returned
    public synchronized void markRetured() {
        if (loanStatus != LoanStatus.ACTIVE && loanStatus != LoanStatus.OVERDUE) {
            throw new IllegalArgumentException("Loan already returned");
        }
        returnDate = LocalDate.now();
        loanStatus = LoanStatus.RETURNED;
    }
}
