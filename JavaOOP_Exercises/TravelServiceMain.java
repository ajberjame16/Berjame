// 19. Travel service
class TravelService {
    public void searchFlights(String from, String to) {
        System.out.println("Searching flights from " + from + " to " + to);
    }
    public void bookReservation(String ref) {
        System.out.println("Booking reservation: " + ref);
    }
    public void cancelReservation(String ref) {
        System.out.println("Cancelling reservation: " + ref);
    }
}

public class TravelServiceMain {
    public static void main(String[] args) {
        TravelService ts = new TravelService();
        ts.searchFlights("Manila", "Cebu");
        ts.bookReservation("Flight123");
        ts.cancelReservation("Flight123");
    }
}