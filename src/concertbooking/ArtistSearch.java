package concertbooking;

import java.util.List;
import java.util.stream.Collectors;

public class ArtistSearch implements SearchService{
    @Override
    public List<Concert> search(List<Concert> allConcerts, String artist) {
        return allConcerts.stream()
                .filter(c -> c.getArtist().equals(artist)).toList();
    }
}
