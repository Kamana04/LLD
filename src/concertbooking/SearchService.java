package concertbooking;

import java.util.List;

public interface SearchService {
    List<Concert> search(List<Concert> allConcerts, String artist);
}
