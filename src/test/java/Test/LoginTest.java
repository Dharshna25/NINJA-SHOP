package Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseTest;
import Page.LoginPage;
import Page.RegisterPage;

public class LoginTest extends BaseTest {
    @Test
    public void verifyValidLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("dharshnaselvi2004@gmail.com", "Dha@123");
        Assert.assertTrue(login.isLoginSuccessful());
    }
    @Test
    public void verifyInvalidLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("dharshnaselvi2004@gmail.com", "wrongpassword");
        String actualMessage = login.getWarningMsg();
        String expectedMessage = "Warning: No match for E-Mail Address and/or Password.";
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @Test
    public void verifyLogout() {
        LoginPage login = new LoginPage(driver);
        login.login("dharshnaselvi2004@gmail.com", "Dha@123");
        login.clickLogout();
        Assert.assertTrue(login.isLogout());
    }

    @Test
    public void verifyRegistration() {
        RegisterPage register = new RegisterPage(driver);
        String email = "user" + System.currentTimeMillis() + "@gmail.com";
        register.Register("Ramesh", "P",email, "9944154933", "ram@123", "ram@123");
        Assert.assertTrue(register.isRegSuccessful());
    }
    @Test
    public void verifyEmptyRegistrationFields() {
        RegisterPage register = new RegisterPage(driver);
        register.clickAccount();
        register.clickRegister();
        register.clickContinuebtn();
        Assert.assertTrue(register.getWarningMsg().contains("Warning"));
    }

    @Test
    public void verifyInvalidEmailFormat() {
        RegisterPage register = new RegisterPage(driver);
        register.clickAccount();
        register.clickRegister();
        register.enterfirstname("Dharshna");
        register.enterlastname("R");
        register.enterEmail("abc");
        register.entertelephone("9876543210");
        register.enterPassword("Test@123");
        register.confirm_pass("Test@123");
        register.clickprivacybox();
        register.clickContinuebtn();
        Assert.assertTrue(register.getEmailVal().equals("abc"));
    }
}