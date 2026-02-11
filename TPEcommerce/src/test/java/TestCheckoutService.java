import org.junit.Test;
import static org.junit.Assert.*;

public class TestCheckoutService {
    @Test
    public void testCheckout() {
        CheckoutService checkoutService = new CheckoutService();
        try {
            checkoutService.checkout(100.0, "creditcard");
            checkoutService.checkout(50.0, "paypal");
            checkoutService.checkout(200.0, "banktransfer");
            try {
                checkoutService.checkout(30.0, "unknown");
            } catch (IllegalArgumentException e) {
                assertEquals("Unknown payment type: unknown", e.getMessage());
                System.out.println("Exception: " + e.getMessage());
            }
        } catch (Exception e) {
            fail("Checkout failed with exception: " + e.getMessage());
        }
    }
}