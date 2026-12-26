package Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.base;
import pages.CartPage;
import pages.ECommercePage;

public class CartTest extends base {

    private CartPage cart;

    @BeforeMethod
    public void login() {
        ECommercePage shop = new ECommercePage(driver);
        shop.openECommerceSite();
        shop.clickBlueLink();
        shop.enterCredentials(
                dataProp.getProperty("ecommerceEmail"),
                dataProp.getProperty("ecommercePassword"));
        shop.clickLogin();
        shop.verifyLoginSuccess();

        cart = new CartPage(driver);
    }

    @Test(priority = 1)
    public void addToCart() throws InterruptedException {
        cart.addToCart();
        Thread.sleep(5000);
    }

    @Test(priority = 2)
    public void removeFromCart() throws InterruptedException {
        cart.addToCart();
        cart.removeFromCart();
        Thread.sleep(5000);
    }

    @Test(priority = 3)
    public void viewCartList() throws InterruptedException {
        cart.addToCart();
        cart.openCart();
        cart.verifyCartList();
        Thread.sleep(5000);
    }
    
    @Test(priority = 4)
    public void removeFromCartListAndBack() throws InterruptedException {
        cart.addToCart();
        cart.openCart();
        cart.verifyCartList();
        cart.removeFromCartList();
        cart.backToShop();
        Thread.sleep(5000);
    }
    
    @Test(priority = 5)
    public void increaseAndDecreaseQuantity() throws InterruptedException {
        cart.addToCart();
        cart.openCart();
        cart.verifyCartList();   // quantity 1
        cart.increaseQuantity(); // 1 -> 2
        cart.decreaseQuantity(); // 2 -> 1
        Thread.sleep(5000);
    }
}