package CarRentalSystem.product;

import java.time.LocalDate;

//to prevent double booking of vehicles
public class DateInterval {
    private final LocalDate dateFrom;
    private final LocalDate dateTo;

    public DateInterval(LocalDate dateFrom, LocalDate dateTo) {
        if (dateTo.isBefore(dateFrom)) {
            throw new IllegalArgumentException("End date can not be before start date");
        }
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;

    }

    public LocalDate getDateFrom() {
        return dateFrom;
    }

    public LocalDate getDateTo() {
        return dateTo;
    }

    public boolean overlap(DateInterval other) {
        return !((this.dateTo.isBefore(other.dateFrom)) || (this.dateFrom.isAfter(other.dateTo)));
    }
}
