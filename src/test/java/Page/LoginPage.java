package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    By myAccount = By.xpath("//span[text()='My Account']");
    By login = By.linkText("Login");
    By email = By.id("input-email");
    By password = By.id("input-password");
    By loginbtn = By.xpath("//input[@value='Login']");
    By accounttxt = By.xpath("//h2[text()='My Account']");
    By logout = By.linkText("Logout");
    By warningMsg = By.xpath("//div[contains(@class,'alert-danger')]");
    By logoutText = By.xpath("//h1[text()='Account Logout']");

    public void clickAccount() {
        driver.findElement(myAccount).click();
    }

    public void clickLogin() {
        driver.findElement(login).click();
    }

    public void enterEmail(String email_id) {
        driver.findElement(email).sendKeys(email_id);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLoginbtn() {
        driver.findElement(loginbtn).click();
    }

    public boolean isLoginSuccessful() {
        return driver.findElement(accounttxt).isDisplayed();
    }
    public String getWarningMsg() {
        return driver.findElement(warningMsg).getText();
    }
    public void clickLogout() {
        driver.findElement(logout).click();
    }
    public boolean isLogout() {
        return driver.findElement(logoutText).isDisplayed();
    }
    public void login(String email, String password) {
        clickAccount();
        clickLogin();
        enterEmail(email);
        enterPassword(password);
        clickLoginbtn();
    }
}