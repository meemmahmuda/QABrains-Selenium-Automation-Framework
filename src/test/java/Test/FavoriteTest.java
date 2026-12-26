package Test;

import org.testng.annotations.Test;

import Base.base;
import pages.ECommercePage;
import pages.FavoritePage;

public class FavoriteTest extends base {

    @Test(priority = 1)
    public void addProductToFavorite() throws InterruptedException {

        ECommercePage shop = new ECommercePage(driver);
        shop.openECommerceSite();
        shop.clickBlueLink();
        shop.enterCredentials(
                dataProp.getProperty("ecommerceEmail"),
                dataProp.getProperty("ecommercePassword"));
        shop.clickLogin();
        shop.verifyLoginSuccess();

        FavoritePage favorite = new FavoritePage(driver);
        favorite.addToFavorite();
        favorite.verifyInFavoritePage();
        Thread.sleep(5000);
    }
}