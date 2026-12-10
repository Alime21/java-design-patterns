public class main {
    public static void main(String[] args) {
        StripeAPI stripeAPI = new StripeAPI();
        PaymentProcessor stripeAdapte = new StripeAdapter(stripeAPI);
        processor.processPayment(100.0);
       } 
}