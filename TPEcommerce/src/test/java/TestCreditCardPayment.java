import org.junit.Test;

import paymentStrategy.CreditCardPayment;
import paymentStrategy.PaymentStrategy;
import static org.junit.Assert.*;

public class TestCreditCardPayment {
    @Test
    public void testCreditCardPayment() {
        PaymentStrategy strategy = new CreditCardPayment();
        try {
            strategy.pay(100.0);
        } catch (Exception e) {
            fail("CreditCardPayment failed with exception: " + e.getMessage());
        }
    }
}
