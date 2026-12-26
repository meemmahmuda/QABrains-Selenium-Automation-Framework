package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private final WebDriverWait wait;

    // Locators
    private final By forgotPasswordButton = By.xpath("//span[normalize-space()='Forgot Password']");
    private final By passwordField = By.id("password"); // login page-er password field
    private final By emailField = By.id("email");
    private final By resetPasswordButton = By.xpath("//button[@type='submit']");
    private final By emailRequiredMessage = By.xpath("//p[normalize-space()='Email is a required field']");
    private final By invalidEmailMessage = By.xpath("//p[normalize-space()='Email must be a valid email']");
    private final By successMessage = By.xpath(
            "//div[@id='success-msg'][contains(.,'Password is reset successfully.')]");
    private final By checkEmailHeading = By.xpath("//h2[normalize-space()='Check Email']");
    private final By emailSentMessage = By.xpath(
            "//div[@id='success-msg']//p[contains(.,'Password has been sent to')]");

    // Constructor
    public ForgotPasswordPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    public void clickForgotPassword() {
        click(forgotPasswordButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(passwordField));
    }

    public boolean isForgotPasswordPageDisplayed() {
        return isVisible(emailField);
    }

    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        field.clear();
        field.sendKeys(email);
    }

    public void clickResetPassword() {
        click(resetPasswordButton);
    }

    public boolean verifyEmailRequiredMessage() {
        return isVisible(emailRequiredMessage);
    }

    public boolean verifyInvalidEmailMessage() {
        return isVisible(invalidEmailMessage);
    }

    public boolean verifyPasswordResetSuccess() {
        return isVisible(successMessage)
                && isVisible(checkEmailHeading)
                && isVisible(emailSentMessage);
    }

    // Element stale hole abar khuje click korbe
    private void click(By locator) {
        wait.until(driver -> {
            driver.findElement(locator).click();
            return true;
        });
    }

    // Timeout-er moddhe dekha gele true, na hole false
    private boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}