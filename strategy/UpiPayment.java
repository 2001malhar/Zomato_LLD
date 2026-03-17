public class UpiPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        // Simulate UPI payment processing
        System.out.println("Processing UPI payment of $" + amount);
        // In a real implementation, integrate with a UPI payment gateway here
        return true; // Assume payment is successful
    }
    
}
