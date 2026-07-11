package concertbooking;

import java.util.List;

public class VenueSearch implements SearchService{
    @Override
    public List<Concert> search(List<Concert> allConcerts, String venue) {
        return allConcerts.stream().filter(c -> c.getVenue().equals(venue)).toList();
    }
}
