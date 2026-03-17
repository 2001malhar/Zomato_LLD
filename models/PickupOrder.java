import java.util.Map;

public class PickupOrder extends Order {

    public PickupOrder(int orderId, User user, Hotel hotel, Map<Item, Integer> items) {
        super(orderId, user, hotel, items);
    }

    @Override
    public String getOrderType() {
        return "PICKUP";
    }
    
}
