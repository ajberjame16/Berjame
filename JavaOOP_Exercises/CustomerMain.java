// 22. Customer and LoyalCustomer
import java.util.*;

class Customer {
    String name, email;
    List<Double> purchases = new ArrayList<>();
    public Customer(String name, String email) {
        this.name = name; this.email = email;
    }
    public void addPurchase(double amt) { purchases.add(amt); }
    public double totalExpenditure() { return purchases.stream().mapToDouble(x -> x).sum(); }
}
class LoyalCustomer extends Customer {
    double discountRate;
    public LoyalCustomer(String name, String email, double rate) {
        super(name, email); discountRate = rate;
    }
    public double applyDiscount() {
        return totalExpenditure() * (1 - discountRate);
    }
}

public class CustomerMain {
    public static void main(String[] args) {
        LoyalCustomer c = new LoyalCustomer("Bob", "bob@example.com", 0.1);
        c.addPurchase(100);
        c.addPurchase(50);
        System.out.println("Total: " + c.totalExpenditure());
        System.out.println("With Discount: " + c.applyDiscount());
    }
}
