import paymentStrategy.BankTransferPayment;
import paymentStrategy.CreditCardPayment;
import paymentStrategy.PayPalPayment;
import paymentStrategy.PaymentStrategy;

public class PaymentFactory {
    public static PaymentStrategy createPayment(String type) {
        return switch (type.toLowerCase()) {
            case "creditcard" -> new CreditCardPayment();
            case "paypal" -> new PayPalPayment();
            case "banktransfer" -> new BankTransferPayment();
            default -> throw new IllegalArgumentException("Unknown payment type: " + type);
        };
    }
}
