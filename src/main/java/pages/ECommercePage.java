package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ECommercePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ECommercePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='E-Commerce Site']")
    private WebElement eCommerceMenu;

    @FindBy(xpath = "//a[@class='text-blue-600']")
    private WebElement blueLink;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@id='password']/following-sibling::button")
    private WebElement eyeBtn;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;


    // Open E-Commerce Site
    public void openECommerceSite() {
        scrollAndClick(eCommerceMenu);
    }


    // Click blue link
    public void clickBlueLink() {
        scrollAndClick(blueLink);
    }


    // Login
    public void verifyLoginPage() {
        wait.until(ExpectedConditions.visibilityOf(emailField));
        Assert.assertTrue(loginBtn.isDisplayed(), "Login page open hoy nai");
    }

    public void enterCredentials(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(email);
        passwordField.sendKeys(password);
    }

    public void clickEye(String expectedType) {
        scrollAndClick(eyeBtn);
        Assert.assertEquals(passwordField.getAttribute("type"), expectedType,
                "Password show/hide kaj kore nai");
    }

    public void clickLogin() {
        scrollAndClick(loginBtn);
    }

    public void verifyLoginSuccess() {
        Assert.assertTrue(
                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("password"))),
                "Login hoy nai");
    }


    private void scrollAndClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}