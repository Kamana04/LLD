package LibraryManagementSystem.service;

import LibraryManagementSystem.domain.Book;
import LibraryManagementSystem.domain.BookCopy;
import LibraryManagementSystem.domain.Loan;
import LibraryManagementSystem.domain.Member;
import LibraryManagementSystem.repo.BookRepository;
import LibraryManagementSystem.repo.InMemoryBookRepo;
import LibraryManagementSystem.repo.InMemoryMemberRepository;
import LibraryManagementSystem.repo.MemberRepository;

public class Library {
    private final BookRepository bookRepository;
    private final LoanService loanService;
    private final MemberRepository memberRepository;


    public Library() {
        this.bookRepository = new InMemoryBookRepo();
        this.memberRepository = new InMemoryMemberRepository();

        FinePolicy finePolicy = new StandardFinePolicy();
        this.loanService = new LoanService(bookRepository,finePolicy);
    }

    //Add book
    public void addBook(Book book) {
        bookRepository.saveBook(book);
    }
    //add book copy
    public void addBookCopy(BookCopy copy) {
        bookRepository.saveCopy(copy);
    }
    // register member
    public void registerMember(Member member) {
        memberRepository.save(member);
    }

    //issue book
    public Loan issueBook(String memberId, String isbn) {
        Member member = memberRepository
                .findById(memberId).orElseThrow(() ->  new IllegalArgumentException("Member not found"));
        return loanService.issueBook(member,isbn);
    }
    //return book
    public double returnBook(String loanId) {
        return loanService.returnBook(loanId);

    }
}
