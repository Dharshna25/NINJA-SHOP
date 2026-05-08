package Test;
import Base.BaseTest;
import Page.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyAddToCart() {
        CartPage cart = new CartPage(driver);
        cart.searchProduct("iPhone");
        cart.addProductToCart();
        cart.openCart();
        Assert.assertEquals(cart.getProductName(), "iPhone");
        Utils.ScreenshotUtil.takeScreenshot(driver, "CartTest");
    }

    @Test
    public void verifyRemoveProduct() {
        CartPage cart = new CartPage(driver);
        cart.searchProduct("iPhone");
        cart.addProductToCart();
        cart.openCart();
        cart.removeProduct();
        Assert.assertTrue(cart.isCartEmpty());
        Utils.ScreenshotUtil.takeScreenshot(driver, "CartTest");
    }
}