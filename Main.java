import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TOMATO APP (Production Grade) ===");

        try {
            // 1. Initialize System (Singleton)
            HotelManager resMgr = HotelManager.getInstance();
            
            Hotel pizzaHut = new Hotel(1, "Pizza Hut", "Downtown", new ArrayList<>());
            pizzaHut.addItemToMenu(new Item("P01", "Cheese Pizza", 12.00));
            pizzaHut.addItemToMenu(new Item("P02", "Pepperoni", 15.00));
            resMgr.addHotel(pizzaHut);

            // 2. User Setup
            User alice = new User(101, "Alice", "123 Baker St");
            
            // 3. User Actions (Adding to Cart)
            alice.getCart().addItem(pizzaHut.getMenu().get(0), 1); // 1 Cheese Pizza
            
            // 4. Create Order using Factory & Enum
            // Note: If we change OrderType.DELIVERY to PICKUP, the logic adapts automatically.
            Order order = OrderFactory.createOrder(OrderType.DELIVERY, alice, pizzaHut);
            
            // 5. Payment (Strategy)
            order.setPaymentStrategy(new CreditCardPayment("4444-5555-6666-7777"));
            
            // 6. Execute
            order.processPayment();
            
            System.out.println("Order Completed Successfully!");

        } catch (Exception e) {
            System.err.println("System Error: " + e.getMessage());
        }
    }
}