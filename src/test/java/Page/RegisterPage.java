package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    WebDriver driver;
     public RegisterPage(WebDriver driver){
         this.driver=driver;
     }
     By myAccount = By.xpath("//span[text()='My Account']");
     By register = By.linkText("Register");
     By firstname = By.id("input-firstname");
     By lastname = By.id("input-lastname");
     By email = By.id("input-email");
     By telephone = By.id("input-telephone");
     By password = By.id("input-password");
     By confirm_password = By.id("input-confirm");
    By policybox = By.name("agree");
    By continuebtn = By.xpath("//input[@value='Continue']");
    By successMsg = By.xpath("//h1[text()='Your Account Has Been Created!']");
    By warningMsg = By.xpath("//div[contains(@class,'alert-danger')]");


     public void clickAccount() {
        driver.findElement(myAccount).click();
     }
     public void clickRegister() {
        driver.findElement(register).click();
     }
     public void enterfirstname(String name) {
        driver.findElement(firstname).sendKeys(name);
     }
     public void enterlastname(String surname) {
        driver.findElement(lastname).sendKeys(surname);
     }
     public void enterEmail(String email_id) {
        driver.findElement(email).sendKeys(email_id);
     }

     public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
     }
     public void entertelephone(String number){
        driver.findElement(telephone).sendKeys(number);
     }
     public void confirm_pass(String confirmpass){
        driver.findElement(confirm_password).sendKeys(confirmpass);
     }
    public void clickprivacybox() {
         driver.findElement(policybox).click();
    }
    public void clickContinuebtn() {
         driver.findElement(continuebtn).click();
    }
    public boolean isRegSuccessful() {
         return driver.findElement(successMsg).isDisplayed();
    }

     public void Register(String firstname, String lastname, String email, String telephone, String password, String confirm_password){
         clickAccount();
         clickRegister();
         enterfirstname(firstname);
         enterlastname(lastname);
         enterEmail(email);
         entertelephone(telephone);
         enterPassword(password);
         confirm_pass(confirm_password);
         clickprivacybox();
         clickContinuebtn();
     }

    public String getWarningMsg() {
        return driver.findElement(warningMsg).getText();
    }

    public String getEmailVal() {
        return driver.findElement(email).getAttribute("value");
    }
}
