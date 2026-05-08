package Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;
import Page.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductSearch() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("mac");
        Assert.assertTrue(productPage.verifyResults());
    }

    @Test
    public void verifyCategoryNav() {
        ProductPage productPage = new ProductPage(driver);
        productPage.openMonitor();
        Assert.assertTrue(productPage.verifyProducts());
    }

    @Test
    public void verifyProductDetails() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("iMac");
        productPage.openProduct("iMac");
        Assert.assertEquals(productPage.getProTitle(), "iMac");
        Assert.assertTrue(productPage.PriceDisplayed());
    }

    @Test
    public void verifyNonExistProduct() {
        ProductPage productPage = new ProductPage(driver);
        productPage.searchProduct("mouse");
        Assert.assertTrue(productPage.Noproductmsg());
    }
}