package Test;
import Base.BaseTest;
import Page.CheckoutPage;
import org.testng.annotations.Test;
public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutFlow() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.searchProduct("iPhone");
        checkout.addProduct();
        checkout.openLoginPage();
        checkout.login("dharshnaselvi2004@gmail.com", "Dha@123");
        checkout.openCart();
        checkout.clickCheckout();
    }
}