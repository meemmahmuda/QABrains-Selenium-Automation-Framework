package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.By;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait.ignoring(StaleElementReferenceException.class);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[normalize-space()='Sample Shirt Name']/parent::div//button[normalize-space()='Add to cart']")
    private WebElement addToCartBtn;

    @FindBy(xpath = "//a[normalize-space()='Sample Shirt Name']/parent::div//button[normalize-space()='Remove from cart']")
    private WebElement removeFromCartBtn;

    @FindBy(xpath = "//span[contains(@class,'flex items-center justify-center w-5 h-5 rounded-2xl absolute top-[-5px] right-[-10px] text-white')]")
    private WebElement cartIcon;

    @FindBy(xpath = "//div[@id='cart']/h3")
    private WebElement cartHeading;

    @FindBy(xpath = "//div[@id='cart']//h3[normalize-space()='Sample Shirt Name']")
    private WebElement cartProductName;

    @FindBy(xpath = "//div[@id='cart']//p[normalize-space()='Quantity']/following-sibling::div/span")
    private WebElement quantity;
    
    @FindBy(xpath = "//div[@id='cart']//button[normalize-space()='Remove']")
    private WebElement removeBtn;

    @FindBy(xpath = "//div[@role='dialog' or @role='alertdialog']//button[normalize-space()='Remove']")
    private WebElement confirmRemoveBtn;

    @FindBy(xpath = "//span[contains(@class,'text-md')]")
    private WebElement backLink;
    
    @FindBy(xpath = "//div[@id='cart']//button[normalize-space()='+']")
    private WebElement plusBtn;

    @FindBy(xpath = "//div[@id='cart']//button[normalize-space()='-']")
    private WebElement minusBtn;
    
    public void increaseQuantity() {
        scrollAndClick(plusBtn);
        verifyQuantity("2");
    }

    public void decreaseQuantity() {
        scrollAndClick(minusBtn);
        verifyQuantity("1");
    }

    private void verifyQuantity(String expected) {
        wait.withMessage("Quantity " + expected + " hoy nai")
            .until(d -> quantity.getText().trim().equals(expected));
    }
    
    public void removeFromCartList() {
        scrollAndClick(removeBtn);
        scrollAndClick(confirmRemoveBtn);

        // Popup bondho ar product remove howa porjonto wait
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[@role='dialog' or @role='alertdialog']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[@id='cart']//h3[normalize-space()='Sample Shirt Name']")));
    }

    public void backToShop() {
        scrollAndClick(backLink);
        Assert.assertTrue(
                wait.until(ExpectedConditions.urlToBe("https://practice.qabrains.com/ecommerce")),
                "E-Commerce page-e fire jay nai");
    }


    public void addToCart() {
        scrollAndClick(addToCartBtn);
        wait.until(ExpectedConditions.visibilityOf(removeFromCartBtn));
    }

    public void removeFromCart() {
        scrollAndClick(removeFromCartBtn);
        wait.until(ExpectedConditions.visibilityOf(addToCartBtn));
    }

    public void openCart() {
        scrollAndClick(cartIcon);
    }

    public void verifyCartList() {
        wait.until(ExpectedConditions.visibilityOf(cartProductName));
        Assert.assertEquals(cartHeading.getText(), "Your Cart", "Cart page open hoy nai");
        Assert.assertEquals(quantity.getText(), "1", "Quantity match kore nai");
    }

    private void scrollAndClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}