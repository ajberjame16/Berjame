// 21. Vehicle, Car, Truck
class Vehicle {
    String make, model;
    int year;
    public Vehicle(String make, String model, int year) {
        this.make = make; this.model = model; this.year = year;
    }
    public void display() {
        System.out.println(make + " " + model + " (" + year + ")");
    }
}
class Car extends Vehicle {
    int trunkSize;
    public Car(String make, String model, int year, int trunkSize) {
        super(make, model, year); this.trunkSize = trunkSize;
    }
    public void display() {
        super.display();
        System.out.println("Trunk size: " + trunkSize + " liters");
    }
}
class Truck extends Vehicle {
    int payload;
    public Truck(String make, String model, int year, int payload) {
        super(make, model, year); this.payload = payload;
    }
    public void display() {
        super.display();
        System.out.println("Payload: " + payload + " kg");
    }
}

public class VehicleMain {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Vios", 2022, 450);
        Truck truck = new Truck("Isuzu", "Elf", 2018, 2000);
        car.display();
        truck.display();
    }
}
