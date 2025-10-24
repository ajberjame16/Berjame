// 27. CustomerOrder and OnlineOrder

class CustomerOrder {
    String orderId, customer, orderDate;
    public CustomerOrder(String orderId, String customer, String orderDate) {
        this.orderId = orderId; this.customer = customer; this.orderDate = orderDate;
    }
}
class OnlineOrder extends CustomerOrder {
    String deliveryAddress, trackingNumber, status;
    public OnlineOrder(String orderId, String customer, String orderDate, String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress; this.trackingNumber = trackingNumber;
    }
    public int calculateDeliveryTime() { return 3; }
    public void updateTrackingStatus(String status) { this.status = status; }
}

public class CustomerOrderMain {
    public static void main(String[] args) {
        OnlineOrder oo = new OnlineOrder("001", "Alice", "2025-10-24", "Manila", "TRK123");
        System.out.println("Delivery time: " + oo.calculateDeliveryTime());
        oo.updateTrackingStatus("Shipped");
    }
}
