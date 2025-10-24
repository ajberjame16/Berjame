// 18. Restaurant menu and ratings
import java.util.*;
class Restaurant {
    private Map<String, Integer> menu = new HashMap<>();
    private List<Integer> ratings = new ArrayList<>();
    public void addItem(String item, int price) { menu.put(item, price); }
    public void removeItem(String item) { menu.remove(item); }
    public void addRating(int rating) { ratings.add(rating); }
    public double getAverageRating() {
        return ratings.stream().mapToInt(i -> i).average().orElse(0.0);
    }
}

public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        r.addItem("Burger", 100);
        r.addRating(5);
        r.addRating(4);
        r.removeItem("Burger");
        System.out.println("Average rating: " + r.getAverageRating());
    }
}