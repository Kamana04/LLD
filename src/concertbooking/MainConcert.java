package concertbooking;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainConcert {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentGatewayService();
        ConcertBookingSystem system = new ConcertBookingSystem(paymentService);

        //setup a concert
        List<Seat> seats = new ArrayList<>();
        seats.add(new Seat("A1", 200.0));
        seats.add(new Seat("A2", 200.0));

        Concert coldPlay = new Concert("C1","Coldplay","bangalore", new Date(),seats);
        system.addConcert(coldPlay);

        // serach for concert
        SearchService artistSearch = new ArtistSearch();
        List<Concert> result = artistSearch.search(List.of(coldPlay), "ColdPlay");

        if(!result.isEmpty()) {
            System.out.println("Concert found");

        }

        List<Seat> seatSelection = List.of(seats.get(0), seats.get(1));
        System.out.println(seatSelection);

        //booking
        System.out.println("");
        List<Seat> secondUserSelection = List.of(seats.get(0)); //A1 is already booked
        String secondResult = system.bookTickets(secondUserSelection);
        System.out.println("Second user response "+ secondResult);

    }
}
