package pages;

import java.nio.channels.SelectableChannel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;


public class RegistrationPage {
	private WebDriver driver;
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//span[normalize-space()='Registration']")
	private WebElement registrationBtn;
	
	@FindBy (xpath = "//input[@id='name']")
	private WebElement nameField;
	
	@FindBy (xpath = "//select[@id='country']")
	private WebElement countyField;
	
	@FindBy (xpath = "//select[@id='account']")
	private WebElement accountType;
	
	@FindBy (xpath = "//input[@id='email']")
	private WebElement emailField;
	
	@FindBy (xpath = "//input[@id='password']")
	private WebElement passwordField;
	
	@FindBy (xpath = "//input[@id='confirm_password']")
	private WebElement confirm_passwordField;
	
	@FindBy (xpath = "//button[@type='submit']")
	private WebElement submitBtn;
	
	@FindBy (xpath = "//span[@class='title text-black text-md']")
	private WebElement registrationSuccessMessag;
	
	@FindBy (xpath = "//p[@class='text-red-500 text-sm mt-1']")
	private WebElement invalidPassword;
	
	public void validRegistrationFlow(String name, String country, String account, String email, String password, String confirmPassword) {
		registrationBtn.click();
		nameField.sendKeys(name);
		
		Select CountrySelect = new Select(countyField);
		CountrySelect.selectByVisibleText(country);
		
		Select accountTypeSelect = new Select(accountType);
		accountTypeSelect.selectByVisibleText(account);
		
		emailField.sendKeys(email);
		
		passwordField.sendKeys(password);
		
		confirm_passwordField.sendKeys(confirmPassword);
		
		submitBtn.click();
		String actualMessage = registrationSuccessMessag.getText();
		Assert.assertEquals(actualMessage, "Registration Successful", "Registration flow show an error");
	}
	
	public void inValidConfirmPasswordRegistrationFlow(String name, String country, String account, String email, String password, String inValidConfirmpassword) {
		registrationBtn.click();
		nameField.sendKeys(name);
		
		Select CountrySelect = new Select(countyField);
		CountrySelect.selectByVisibleText(country);
		
		Select accountTypeSelect = new Select(accountType);
		accountTypeSelect.selectByVisibleText(account);
		
		emailField.sendKeys(email);
		
		passwordField.sendKeys(password);
		
		confirm_passwordField.sendKeys(inValidConfirmpassword);
		
		submitBtn.click();
		String actualMessage = invalidPassword.getText();
		Assert.assertEquals(actualMessage, "Passwords must match", "Passwords must match error not visible");
	}
}
