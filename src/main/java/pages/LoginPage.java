package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;

    @FindBy(xpath = "//p[normalize-space()='Email is a required field']")
    private WebElement emailRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Password is a required field']")
    private WebElement passwordRequiredMessage;

    @FindBy(xpath = "//span[@class='title text-black text-md']")
    private WebElement loginSuccessMessage;

    @FindBy(xpath = "//h2[normalize-space()='Login Successful']")
    private WebElement successHeading;

    @FindBy(xpath = "//button[normalize-space()='Logout']")
    private WebElement logoutBtn;
    
    @FindBy(xpath = "//span[normalize-space()='Your password is invalid!']")
    private WebElement invalidPasswordMessage;
    
    @FindBy(xpath = "//span[normalize-space()='Your email is invalid!']")
    private WebElement invalidEmailMessage;


    // Valid Login
    public void validLogin(String email, String password) {

        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        loginBtn.click();

        Assert.assertTrue(successHeading.isDisplayed(),
                "Login Successful heading is not displayed");

        Assert.assertEquals(loginSuccessMessage.getText(),
                "Login Successful",
                "Login success message does not match");

        Assert.assertTrue(logoutBtn.isDisplayed(),
                "Logout button is not displayed");
    }


    // Login with Empty Fields
    public void emptyFieldLogin() {

        emailField.clear();
        passwordField.clear();

        loginBtn.click();

        Assert.assertTrue(emailRequiredMessage.isDisplayed(),
                "Email required message is not displayed");

        Assert.assertTrue(passwordRequiredMessage.isDisplayed(),
                "Password required message is not displayed");
    }
    
    // Login with Invalid Password
    public void invalidPasswordLogin(String email, String password) {

        emailField.sendKeys(email);
        passwordField.sendKeys(password);

        loginBtn.click();

        Assert.assertTrue(invalidPasswordMessage.isDisplayed(),
                "Invalid password message is not displayed");

        Assert.assertEquals(invalidPasswordMessage.getText(),
                "Your password is invalid!",
                "Invalid password message does not match");

        Assert.assertTrue(emailField.isDisplayed(),
                "Login form is not displayed");

    }
    
    // Login with Invalid Email
    public void invalidEmailLogin(String email, String password) {

        emailField.sendKeys(email);
        passwordField.sendKeys(password);

        loginBtn.click();

        Assert.assertTrue(invalidEmailMessage.isDisplayed(),
                "Invalid email message is not displayed");

        Assert.assertEquals(invalidEmailMessage.getText(),
                "Your email is invalid!",
                "Invalid email message does not match");

        Assert.assertTrue(emailField.isDisplayed(),
                "Login form is not displayed");

    }


    // Logout
    public void logout() {

        logoutBtn.click();

        Assert.assertTrue(emailField.isDisplayed(),
                "User is not redirected to Login form");
    }

}