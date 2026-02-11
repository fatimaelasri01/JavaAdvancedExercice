import org.junit.Test;
import paymentStrategy.PaymentStrategy;
import paymentStrategy.PayPalPayment;
import static org.junit.Assert.*;

public class TestPayPalPayment {
   @Test
    public void testPayPalPayment() {
        PaymentStrategy strategy = new PayPalPayment();
        try {
            strategy.pay(100.0);
        } catch (Exception e) {
            fail("PayPalPayment failed with exception: " + e.getMessage());
        }
    } 
}
