// 17. Movie and reviews
import java.util.*;
class Movie {
    private String title, director;
    private List<String> actors, reviews = new ArrayList<>();
    public Movie(String title, String director, List<String> actors) {
        this.title = title; this.director = director; this.actors = actors;
    }
    public void addReview(String r) { reviews.add(r); }
    public List<String> getReviews() { return reviews; }
}

public class MovieMain {
    public static void main(String[] args) {
        Movie m = new Movie("Inception", "Nolan", List.of("Leo", "Tom"));
        m.addReview("Great movie!");
        System.out.println(m.getReviews());
    }
}
