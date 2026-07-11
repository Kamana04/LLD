package concertbooking;

public class Seat {

    private String seatId;
    private double price;
    private SeatStatus status;

    public Seat(String seatId, double price) {
        this.seatId = seatId;
        this.price = price;
        this.status = SeatStatus.AVAILABLE;
    }

    public String getSeatId() {
        return seatId;
    }

    public void setSeatId(String seatId) {
        this.seatId = seatId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }


    public synchronized boolean lock() {
        if(this.status == SeatStatus.AVAILABLE) {
            this.status = SeatStatus.LOCKED;
                return true;
        }
        return false;

    }
    public synchronized void release() {
        if(this.status == SeatStatus.LOCKED) {
          this.status = SeatStatus.AVAILABLE;

        }
    }
    public synchronized void book() {
            this.status = SeatStatus.BOOKED;


    }
}
