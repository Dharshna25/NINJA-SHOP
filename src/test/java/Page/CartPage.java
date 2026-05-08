package Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.name("search");
    By searchButton = By.xpath("//button[@class='btn btn-default btn-lg']");
    By addToCartButton = By.xpath("//button[contains(@onclick,'cart.add')]");
    By productName = By.xpath("//td[@class='text-left']/a");
    By removeButton = By.xpath("//button[contains(@onclick,'cart.remove')]");
    By emptyCartMessage = By.xpath("//div[@id='content']/p");


    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public void addProductToCart() {
        driver.findElement(addToCartButton).click();
    }

    public void openCart() {
        driver.get("https://tutorialsninja.com/demo/index.php?route=checkout/cart");
    }

    public String getProductName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

    public void removeProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton)).click();
    }

    public boolean isCartEmpty() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).getText().contains("Your shopping cart is empty!");
    }
}