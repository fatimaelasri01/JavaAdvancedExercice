import paymentStrategy.BankTransferPayment;
import paymentStrategy.PaymentStrategy;

import org.junit.Test;
import static org.junit.Assert.*;

public class TestBankTransferPayment {
    @Test
    public void testBankTransferPayment() {
        PaymentStrategy strategy = new BankTransferPayment();
        try {
            strategy.pay(100.0);
        } catch (Exception e) {
            fail("TestBankTransferPayment failed with exception: " + e.getMessage());
        }
    }
}
