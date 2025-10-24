// 8. TrafficLight example

class TrafficLight {
    private String color;
    private int duration;
    public TrafficLight(String color, int duration) {
        this.color = color; this.duration = duration;
    }
    public void changeColor(String color) { this.color = color; }
    public boolean isRed() { return "Red".equalsIgnoreCase(color); }
    public boolean isGreen() { return "Green".equalsIgnoreCase(color); }
}

public class TrafficLightMain {
    public static void main(String[] args) {
        TrafficLight t = new TrafficLight("Red", 60);
        t.changeColor("Green");
        System.out.println("Is Red? " + t.isRed());
        System.out.println("Is Green? " + t.isGreen());
    }
}
