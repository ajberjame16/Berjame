// 13. Inventory example
import java.util.*;

class Inventory {
    private Map<String, Integer> products = new HashMap<>();
    public void addProduct(String name, int qty) { products.put(name, qty); }
    public void removeProduct(String name) { products.remove(name); }
    public void checkLowInventory(int threshold) {
        for (var entry : products.entrySet()) {
            if (entry.getValue() < threshold) {
                System.out.println(entry.getKey() + " is low in inventory.");
            }
        }
    }
}

public class InventoryMain {
    public static void main(String[] args) {
        Inventory i = new Inventory();
        i.addProduct("Milk", 2);
        i.addProduct("Eggs", 5);
        i.removeProduct("Milk");
        i.checkLowInventory(3);
    }
}
