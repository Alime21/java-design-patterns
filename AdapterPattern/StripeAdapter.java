package AdapterPattern;

public class StripeAdapter implements PaymentProcessor {
    private StripeAPI stripeAPI;

    public StripeAdapte (StripeAPI stripeAPI) {
        this.stipeAPI = stripeAPI;
    }

    @Override 
    public void processPayment(double amount) {
        stripeAPI.makeCharge(amount);
    }
}
