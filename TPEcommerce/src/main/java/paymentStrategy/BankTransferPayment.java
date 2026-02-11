package paymentStrategy;
public class BankTransferPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid with Bank Transfer : " + amount);
    }
}