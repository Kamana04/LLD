package concertbooking;

import java.util.ArrayList;
import java.util.List;

public class ConcertBookingSystem {

    private List<Concert> concerts = new ArrayList<>();
    private PaymentService paymentService;

    public ConcertBookingSystem(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void addConcert(Concert concert) {
        concerts.add(concert);

    }

    public synchronized String bookTickets(List<Seat> selectedSeats) {
        List<Seat> lockedSeats = new ArrayList<>();

        try {
            // lock all seats
            for(Seat seat : selectedSeats) {
                if(seat.lock()) {
                    lockedSeats.add(seat);
                } else {
                    throw new Exception("Seat "+seat.getSeatId()+" is already exists");
                }
            }
            // calculate total payment
            double totalAmount = selectedSeats.stream().mapToDouble(Seat::getPrice).sum();
            boolean process = paymentService.process(totalAmount);
            if(process) {
                selectedSeats.forEach(Seat :: book);
                System.out.println("Booking Successful... sending email confirmation");
                return "SUCCESS";
            } else {
                throw new Exception("Payment failed");
            }
        } catch (Exception e) {
            //release any seat that were locked during this  attempt
            lockedSeats.forEach(Seat :: release);
            System.err.println("Booking failed: "+e.getMessage());
            return "Failure";
        }

    }

}
