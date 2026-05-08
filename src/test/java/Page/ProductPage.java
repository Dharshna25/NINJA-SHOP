package Page;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class ProductPage {

    WebDriver driver;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchbox = By.name("search");
    By searchbtn = By.xpath("//button[@class='btn btn-default btn-lg']");
    By productnames = By.xpath("//div[@class='product-thumb']//h4");
    By component = By.linkText("Components");
    By monitors = By.linkText("Monitors (2)");
    By noProductMessage = By.xpath("//p[text()='There is no product that matches the search criteria.']");
    By productTitle = By.xpath("//div[@id='content']//h1");
    By productPrice = By.xpath("//ul[@class='list-unstyled']//h2");

    public void searchProduct(String product) {
        driver.findElement(searchbox).sendKeys(product);
        driver.findElement(searchbtn).click();
    }
    public boolean verifyResults() {
        List<WebElement> products = driver.findElements(productnames);
        return products.size() > 0;
    }
    public void openMonitor() {
        driver.findElement(component).click();
        driver.findElement(monitors).click();
    }
    public boolean verifyProducts() {
        List<WebElement> products = driver.findElements(productnames);
        return products.size() > 0;
    }
    public void openProduct(String productName) {
        driver.findElement(By.linkText(productName)).click();
    }
    public String getProTitle() {
        return driver.findElement(productTitle).getText();
    }
    public boolean PriceDisplayed() {
        return driver.findElement(productPrice).isDisplayed();
    }
    public boolean Noproductmsg() {
        return driver.findElement(noProductMessage).isDisplayed();
    }
}