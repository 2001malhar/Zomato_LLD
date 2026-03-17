import java.util.Map;

public abstract class Order {
    private int orderId;
    private User user;
    private Hotel hotel;
    private Map<Item, Integer> items;
    private double totalAmount;
    private PaymentStrategy paymentStrategy;

    public Order(int orderId, User user, Hotel hotel, Map<Item, Integer> items) {
        this.orderId = orderId;
        this.user = user;
        this.hotel = hotel;
        this.items = items;
        this.totalAmount = calculateTotal();
    }

    public int getOrderId() { return orderId; }
    public User getUser() { return user; }
    public Hotel getHotel() { return hotel; }
    public Map<Item, Integer> getItems() { return items; }


    private double calculateTotal() {
        double sum = 0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            sum += entry.getKey().getPrice() * entry.getValue();
        }
        return sum;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }


    public boolean processPayment() {
        if (paymentStrategy == null) {
            System.out.println("No payment method selected.");
            return false;
        }
        System.out.println("Processing Order #" + orderId + " for User: " + user.getName());
        return paymentStrategy.pay(totalAmount);
    }    

    public abstract String getOrderType();

}