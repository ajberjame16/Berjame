// 28. Reservation, ResortReservation, RailwayReservation
class Reservation {
    String id, customer, date;
    public Reservation(String id, String customer, String date) {
        this.id = id; this.customer = customer; this.date = date;
    }
    public void display() {
        System.out.println("Reservation for " + customer + " on " + date);
    }
}
class ResortReservation extends Reservation {
    int roomNumber;
    public ResortReservation(String id, String customer, String date, int roomNumber) {
        super(id, customer, date); this.roomNumber = roomNumber;
    }
    public void modifyDetails(String customer, String date, int roomNumber) {
        this.customer = customer; this.date = date; this.roomNumber = roomNumber;
    }
}
class RailwayReservation extends Reservation {
    String seatNumber;
    public RailwayReservation(String id, String customer, String date, String seatNumber) {
        super(id, customer, date); this.seatNumber = seatNumber;
    }
    public void modifyDetails(String customer, String date, String seatNumber) {
        this.customer = customer; this.date = date; this.seatNumber = seatNumber;
    }
}

public class ReservationMain {
    public static void main(String[] args) {
        ResortReservation rr = new ResortReservation("R001", "Bob", "2025-11-01", 101);
        RailwayReservation rail = new RailwayReservation("RR001", "Alice", "2025-12-10", "A12");
        rr.display();
        rail.display();
        rr.modifyDetails("Bob Jr.", "2025-11-02", 102);
    }
}
