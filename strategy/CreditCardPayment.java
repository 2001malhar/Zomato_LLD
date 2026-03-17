public class CreditCardPayment implements PaymentStrategy {

    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        // Simulate credit card payment processing
        System.out.println("Processing credit card payment of $" + amount + " using card number " + cardNumber);
        // In a real implementation, integrate with a payment gateway here
        return true; // Assume payment is successful
    }


    
}
