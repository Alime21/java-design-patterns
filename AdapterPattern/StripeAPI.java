package AdapterPattern;

public class StripeAPI {
    public void makeCharge(double amount) {
        System.out.println("Processing payment of $" + amount + " through Stripe.");
    }
    
}
