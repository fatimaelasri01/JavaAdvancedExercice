package paymentStrategy;
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid with PayPal : " + amount);
    }
}
