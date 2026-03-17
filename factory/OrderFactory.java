import java.util.Map;

public class OrderFactory {

    public static Order createOrder(OrderType type, User user, Hotel hotel) {

        if (user.getCart().isEmpty()) {
            System.out.println("Cart is empty. Cannot create order.");
        }

        int orderId = (int) (System.currentTimeMillis() % 100000); 
        Map<Item, Integer> items = user.getCart().getItemsCopy();
        
        switch(type) {
            case DELIVERY:
                String address = user.getAddress();
                return new DeliveryOrder(orderId, user, hotel, items, address);
            case PICKUP:
                return new PickupOrder(orderId, user, hotel, items);
            default:
                throw new IllegalArgumentException("Invalid order type");
        }
    }

    }
