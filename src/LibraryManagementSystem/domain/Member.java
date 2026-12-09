package LibraryManagementSystem.domain;

//Represents a registered library user.
public class Member {
    private final String memberId;
    private final String name;
    private final int maxBooksAllowed;
    private double unpaidFines;

    public Member(String memberId, String name) {
        this.maxBooksAllowed = 5;
        this.memberId = memberId;
        this.name = name;
        this.unpaidFines = 0;
    }

    public int getMaxBooksAllowed() {
        return maxBooksAllowed;
    }


    public String getMemberId() {
        return memberId;
    }


    public String getName() {
        return name;
    }

    public double getUnpaidFines() {
        return unpaidFines;
    }

    //add fine
    public synchronized void addFine(double amount) {
        unpaidFines += amount;
    }
    //pay fine
    public synchronized void payFine(double amount) {
        if (amount <= 0 || amount > unpaidFines) {
            throw new IllegalArgumentException("Invalid payment");
        }
        unpaidFines -= amount;
    }
}
