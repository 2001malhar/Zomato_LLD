import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private static OrderManager instance = null;
    private OrderManager() {}
    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    private List<Order> orders = new ArrayList<>();
    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Order #" + order.getOrderId() + " placed successfully.");
    }

    public List<Order> getOrders() {
        return orders;
    }
    
}
