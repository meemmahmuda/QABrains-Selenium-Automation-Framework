package Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.base;
import pages.ECommercePage;

public class ECommerceTest extends base {

    private ECommercePage shop;

    @BeforeMethod
    public void goToLoginPage() {
        shop = new ECommercePage(driver);
        shop.openECommerceSite();
        shop.clickBlueLink();
    }

    @Test(priority = 1)
    public void openLoginPage() {
        shop.verifyLoginPage();
    }

    @Test(priority = 2)
    public void showPassword() {
        shop.enterCredentials("", "Password123");
        shop.clickEye("text");
    }

    @Test(priority = 3)
    public void hidePassword() {
        shop.enterCredentials("", "Password123");
        shop.clickEye("text");
        shop.clickEye("password");
    }

    @Test(priority = 4)
    public void emptyFieldLogin() {
        shop.verifyLoginPage();
        shop.clickLogin();
        shop.verifyLoginPage();
    }

    @Test(priority = 5)
    public void validLogin() {
        shop.enterCredentials(
                dataProp.getProperty("ecommerceEmail"),
                dataProp.getProperty("ecommercePassword"));
        shop.clickLogin();
        shop.verifyLoginSuccess();
    }
}