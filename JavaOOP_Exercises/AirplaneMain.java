// 12. Airplane example
class Airplane {
    private String flightNumber, destination, departureTime;
    private boolean delayed = false;
    public Airplane(String flightNumber, String destination, String departureTime) {
        this.flightNumber = flightNumber; this.destination = destination; this.departureTime = departureTime;
    }
    public void checkStatus() {
        System.out.println("Flight " + flightNumber + " to " + destination + (delayed ? " is delayed" : " is on time."));
    }
    public void delay() { delayed = true; }
}

public class AirplaneMain {
    public static void main(String[] args) {
        Airplane a = new Airplane("FL123", "Manila", "10:00 AM");
        a.checkStatus();
        a.delay();
    }
}