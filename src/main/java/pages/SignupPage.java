package pages;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignupPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public SignupPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		PageFactory.initElements(driver, this);
	}

	// Home Page: Registration Button

	@FindBy(xpath = "//span[normalize-space()='Registration']")
	private WebElement registrationButton;

	// Signup Form Fields

	@FindBy(id = "name")
	private WebElement nameField;

	@FindBy(id = "country")
	private WebElement countryDropdown;

	@FindBy(id = "account")
	private WebElement accountDropdown;

	@FindBy(id = "email")
	private WebElement emailField;

	@FindBy(id = "password")
	private WebElement passwordField;

	@FindBy(id = "confirm_password")
	private WebElement confirmPasswordField;

	@FindBy(xpath = "//form//button[@type='submit']")
	private WebElement signupButton;

	// Empty Field Validation Messages

	@FindBy(xpath = "//p[normalize-space()='Name is a required field']")
	private WebElement nameRequiredMessage;

	@FindBy(xpath = "//p[normalize-space()='Country is a required field']")
	private WebElement countryRequiredMessage;

	@FindBy(xpath = "//p[normalize-space()='Account is a required field']")
	private WebElement accountRequiredMessage;

	@FindBy(xpath = "//p[normalize-space()='Email is a required field']")
	private WebElement emailRequiredMessage;

	@FindBy(xpath = "//p[normalize-space()='Password is a required field']")
	private WebElement passwordRequiredMessage;

	@FindBy(xpath = "//p[normalize-space()='Confirm Password is required']")
	private WebElement confirmPasswordRequiredMessage;
	
	@FindBy(xpath = "//input[@id='password']/following-sibling::button")
	private WebElement passwordEyeButton;

	@FindBy(xpath = "//input[@id='confirm_password']/following-sibling::button")
	private WebElement confirmPasswordEyeButton;

	// Password Validation Messages

	@FindBy(xpath = "//p[normalize-space()='Password must be at least 6 characters']")
	private WebElement passwordMinLengthMessage;

	@FindBy(xpath = "//p[normalize-space()='Passwords must match']")
	private WebElement passwordMismatchMessage;

	// Successful Signup Elements

	@FindBy(xpath = "//span[normalize-space()='Registration Successful']")
	private WebElement registrationSuccessToast;

	@FindBy(xpath = "//div[@id='success-msg']//h2[normalize-space()='Registration Successful']")
	private WebElement registrationSuccessHeading;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement loginButton;

	// Navigate from Home Page to Registration Page

	public void clickRegistrationButton() {

		wait.until(ExpectedConditions.elementToBeClickable(registrationButton));

		registrationButton.click();

		// Wait until Registration Form is displayed
		wait.until(ExpectedConditions.visibilityOf(nameField));
	}

	// Signup Form Actions

	public void enterName(String name) {
		nameField.sendKeys(name);
	}

	public void selectCountry(String country) {

		Select select = new Select(countryDropdown);
		select.selectByVisibleText(country);
	}

	public void selectAccountType(String accountType) {

		Select select = new Select(accountDropdown);
		select.selectByVisibleText(accountType);
	}

	public void enterEmail(String email) {
		emailField.sendKeys(email);
	}

	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}

	public void enterConfirmPassword(String confirmPassword) {
		confirmPasswordField.sendKeys(confirmPassword);
	}
	
	public void showPasswords() {
	    if (passwordField.getAttribute("type").equals("password")) {
	        passwordEyeButton.click();
	    }

	    if (confirmPasswordField.getAttribute("type").equals("password")) {
	        confirmPasswordEyeButton.click();
	    }
	}

	// Click Signup Button

	public void clickSignupButton() {

		wait.until(ExpectedConditions.elementToBeClickable(signupButton));

		signupButton.click();
	}

	// Test Case 01: Empty Signup

	public boolean verifyRequiredMessages() {

		return wait
				.until(ExpectedConditions.visibilityOfAllElements(
						Arrays.asList(nameRequiredMessage, countryRequiredMessage, accountRequiredMessage,
								emailRequiredMessage, passwordRequiredMessage, confirmPasswordRequiredMessage)))
				.size() == 6;
	}

	// Test Case 02: Password Minimum Length

	public boolean verifyPasswordValidation() {

		wait.until(ExpectedConditions.visibilityOf(passwordMinLengthMessage));

		return passwordMinLengthMessage.isDisplayed();
	}

	// Test Case 03: Password Mismatch

	public boolean verifyPasswordMismatch() {

		wait.until(ExpectedConditions.visibilityOf(passwordMismatchMessage));

		return passwordMismatchMessage.isDisplayed();
	}

	// Test Case 04: Successful Signup

	public boolean verifyRegistrationSuccess() {

		wait.until(ExpectedConditions.visibilityOf(registrationSuccessHeading));

		return registrationSuccessHeading.isDisplayed();
	}

	// Verify Signup Form

	public boolean isSignupFormDisplayed() {

		return nameField.isDisplayed() && countryDropdown.isDisplayed() && accountDropdown.isDisplayed()
				&& emailField.isDisplayed() && passwordField.isDisplayed() && confirmPasswordField.isDisplayed()
				&& signupButton.isDisplayed();
	}

	// Login Button after Successful Registration

	public void clickLoginButton() {

		wait.until(ExpectedConditions.elementToBeClickable(loginButton));

		loginButton.click();
	}

}