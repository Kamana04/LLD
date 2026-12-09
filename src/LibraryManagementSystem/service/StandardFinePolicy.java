package LibraryManagementSystem.service;

public class StandardFinePolicy implements FinePolicy{

    private static final double FINE_PER_DAY = 5.0;

    @Override
    public double calculateFine(long overdueDays) {
        return Math.max(0,overdueDays) * FINE_PER_DAY;
    }
}
