// 26. Event, Seminar, MusicalPerformance
import java.util.*;

class Event {
    String name, date, location;
    public Event(String name, String date, String location) {
        this.name = name; this.date = date; this.location = location;
    }
    public void display() {
        System.out.println(name + " on " + date + " at " + location);
    }
    public boolean conflictsWith(Event other) {
        return this.date.equals(other.date) && this.location.equals(other.location);
    }
}
class Seminar extends Event {
    int speakers;
    public Seminar(String name, String date, String location, int speakers) {
        super(name, date, location); this.speakers = speakers;
    }
    public void display() {
        super.display();
        System.out.println("Speakers: " + speakers);
    }
}
class MusicalPerformance extends Event {
    List<String> performers;
    public MusicalPerformance(String name, String date, String location, List<String> performers) {
        super(name, date, location); this.performers = performers;
    }
    public void display() {
        super.display();
        System.out.println("Performers: " + performers);
    }
}

public class EventMain {
    public static void main(String[] args) {
        Seminar s = new Seminar("OOP Seminar", "2025-10-25", "Auditorium", 4);
        MusicalPerformance m = new MusicalPerformance("Rock Night", "2025-10-25", "Hall", List.of("Band A", "Band B"));
        s.display();
        m.display();
        System.out.println("Conflict: " + s.conflictsWith(m));
    }
}
