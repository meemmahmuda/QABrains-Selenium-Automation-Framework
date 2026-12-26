package Test;

import org.testng.annotations.Test;

import Base.base;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ECommercePage;

public class CheckoutTest extends base {

    @Test
    public void completeOrder() throws InterruptedException {

        ECommercePage shop = new ECommercePage(driver);
        shop.openECommerceSite();
        shop.clickBlueLink();
        shop.enterCredentials(
                dataProp.getProperty("ecommerceEmail"),
                dataProp.getProperty("ecommercePassword"));
        shop.clickLogin();
        shop.verifyLoginSuccess();

        CartPage cart = new CartPage(driver);
        cart.addToCart();
        cart.openCart();
        cart.verifyCartList();
        cart.increaseQuantity(); // quantity 2

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillInformation(
                dataProp.getProperty("firstName"),
                dataProp.getProperty("lastName"),
                dataProp.getProperty("zipCode"));
        checkout.verifyOverview("$104.98");
        checkout.finishOrder();
        Thread.sleep(5000);
        checkout.backAndVerifyEmptyCart();
        Thread.sleep(5000);
    }
}