package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait.ignoring(StaleElementReferenceException.class);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Checkout']")
    private WebElement checkoutBtn;

    @FindBy(xpath = "//label[normalize-space()='First Name']/following-sibling::input")
    private WebElement firstNameField;

    @FindBy(xpath = "//label[normalize-space()='Last Name']/following-sibling::input")
    private WebElement lastNameField;

    @FindBy(xpath = "//label[normalize-space()='Zip Code']/following-sibling::input")
    private WebElement zipCodeField;

    @FindBy(xpath = "//span[normalize-space()='Continue']")
    private WebElement continueBtn;

    @FindBy(xpath = "//div[@id='checkout-overview']//p[starts-with(normalize-space(),'Total :')]")
    private WebElement totalPrice;

    @FindBy(xpath = "//span[normalize-space()='Finish']")
    private WebElement finishBtn;

    @FindBy(xpath = "//h3[normalize-space()='Thank you for your order!']")
    private WebElement thankYouMessage;
    
    @FindBy(xpath = "//h1[normalize-space()='Your cart is empty.']")
    private WebElement emptyCartMessage;


    public void backAndVerifyEmptyCart() {
        driver.navigate().back();

        wait.until(ExpectedConditions.urlContains("/checkout-overview"));
        wait.until(ExpectedConditions.visibilityOf(emptyCartMessage));
        Assert.assertEquals(emptyCartMessage.getText(), "Your cart is empty.",
                "Back korar por cart empty hoy nai");
    }


    public void fillInformation(String firstName, String lastName, String zipCode) {
        scrollAndClick(checkoutBtn);
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(zipCodeField, zipCode);
        scrollAndClick(continueBtn);
    }

    public void verifyOverview(String expectedTotal) {
        wait.until(ExpectedConditions.visibilityOf(totalPrice));
        Assert.assertEquals(totalPrice.getText().trim(), "Total : " + expectedTotal,
                "Total price match kore nai");
    }

    public void finishOrder() {
        scrollAndClick(finishBtn);
        wait.until(ExpectedConditions.visibilityOf(thankYouMessage));
        Assert.assertTrue(thankYouMessage.isDisplayed(), "Order complete hoy nai");
    }

    private void type(WebElement field, String value) {
        wait.until(ExpectedConditions.visibilityOf(field));
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), value); // ager value replace
    }

    private void scrollAndClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}