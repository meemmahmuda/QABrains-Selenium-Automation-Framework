package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class formSubmissionPage {
private WebDriver driver;
	
	public formSubmissionPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//span[normalize-space()='Form Submission']")
	private WebElement formSubmissionBtn;
	
	@FindBy (xpath = "//input[@id='file']")
	private WebElement fileUploadField;
	
	public void fileUpload() {
		formSubmissionBtn.click();
		fileUploadField.sendKeys(System.getProperty("user.dir")+"\\Screenshot 2026-12-05 120317.png");
	}
}
