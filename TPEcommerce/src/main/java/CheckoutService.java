import paymentStrategy.PaymentStrategy;

public class CheckoutService {

    public void checkout(double amount, String methode) {
        PaymentStrategy strategy = PaymentFactory.createPayment(methode);
        strategy.pay(amount);
    }
}
