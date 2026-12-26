package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class FavoritePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public FavoritePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[normalize-space()='Sample Shirt Name']/parent::div//span[@role='button']/button")
    private WebElement favoriteBtn;

    @FindBy(xpath = "//a[normalize-space()='Sample Shirt Name']")
    private WebElement productName;
    
    @FindBy(xpath = "//span[@class='user-name font-bold text-xs sm:text-[15px]']")
    private WebElement userName;
    
    @FindBy(xpath = "//*[contains(text(),'Favorite')]")
    private WebElement favoriteMenu;


    // Click Favorite (heart)
    public void addToFavorite() {
        wait.until(ExpectedConditions.visibilityOf(favoriteBtn));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", favoriteBtn);
        wait.until(ExpectedConditions.elementToBeClickable(favoriteBtn)).click();

        // Heart red howa porjonto wait
        wait.until(ExpectedConditions.attributeContains(favoriteBtn, "style", "255, 0, 0"));
    }
    
    // User name click kore Favorite product check
    public void verifyInFavoritePage() {
        String oldUrl = driver.getCurrentUrl();

        // User name click -> menu open
        wait.until(ExpectedConditions.elementToBeClickable(userName)).click();

        // Menu theke Favorite click
        wait.until(ExpectedConditions.elementToBeClickable(favoriteMenu)).click();

        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));

        wait.until(ExpectedConditions.visibilityOf(productName));
        wait.until(ExpectedConditions.attributeContains(favoriteBtn, "style", "255, 0, 0"));
    }

}