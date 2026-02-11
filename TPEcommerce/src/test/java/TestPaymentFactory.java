import org.junit.Test;

import paymentStrategy.CreditCardPayment;
import paymentStrategy.PaymentStrategy;
import paymentStrategy.PayPalPayment;

import static org.junit.Assert.*;

public class TestPaymentFactory {

    @Test
    public void testCreateCreditCardPayment() {
        PaymentStrategy strategy = PaymentFactory.createPayment("creditcard");
        assertTrue(strategy instanceof CreditCardPayment);
    }

    @Test
    public void testCreatePayPalPayment() {
        PaymentStrategy strategy = PaymentFactory.createPayment("paypal");
        assertTrue(strategy instanceof PayPalPayment);
    }

    @Test
    public void testCreateUnknownPayment() {
        try {
            PaymentStrategy strategy = PaymentFactory.createPayment("unknown");
            fail("Expected IllegalArgumentException for unknown payment type");
        } catch (IllegalArgumentException e) {
            assertEquals("Unknown payment type: unknown", e.getMessage());
            System.out.println("Exception: " + e.getMessage());
        }
    }   
}