// 24. ElectronicsProduct and WashingMachine

class ElectronicsProduct {
    String id, name;
    double price;
    public ElectronicsProduct(String id, String name, double price) {
        this.id = id; this.name = name; this.price = price;
    }
    public void applyDiscount(double rate) { price = price * (1 - rate); }
    public double getPrice() { return price; }
}
class WashingMachine extends ElectronicsProduct {
    int warrantyPeriod;
    public WashingMachine(String id, String name, double price, int warranty) {
        super(id, name, price); warrantyPeriod = warranty;
    }
    public void extendWarranty(int years) { warrantyPeriod += years; }
}

public class ElectronicsProductMain {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine("1001", "LG Turbo", 20000, 2);
        wm.applyDiscount(0.1);
        wm.extendWarranty(1);
        System.out.println("Final price: " + wm.getPrice());
    }
}
