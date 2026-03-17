import java.util.Map;

public class DeliveryOrder extends Order {

    private String deliveryAddress;

    public DeliveryOrder(int orderId, User user, Hotel hotel, Map<Item, Integer> items, String address) {
        super(orderId, user, hotel, items);
        this.deliveryAddress = address;
    }

    @Override
    public String getOrderType() {
        return "DELIVERY to " + deliveryAddress;
    }
    
}
