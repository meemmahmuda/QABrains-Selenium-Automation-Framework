package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Form_SubmissionPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public Form_SubmissionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait.ignoring(StaleElementReferenceException.class);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Form Submission']")
    private WebElement formSubmissionMenu;

    @FindBy(xpath = "//input[@id='name']")
    private WebElement nameField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitBtn;

    @FindBy(xpath = "//p[normalize-space()='Name is a required field']")
    private WebElement nameRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Email is a required field']")
    private WebElement emailRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Contact is a required field']")
    private WebElement contactRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Upload File is a required field']")
    private WebElement fileRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Color is a required field']")
    private WebElement colorRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Food is a required field']")
    private WebElement foodRequiredMessage;

    @FindBy(xpath = "//p[normalize-space()='Country is a required field']")
    private WebElement countryRequiredMessage;
    
    
    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "contact")
    private WebElement contactField;

    @FindBy(id = "date")
    private WebElement dateField;

    @FindBy(id = "file")
    private WebElement fileField;

    @FindBy(id = "Red")
    private WebElement redRadio;

    @FindBy(id = "Green")
    private WebElement greenRadio;

    @FindBy(id = "Blue")
    private WebElement blueRadio;

    @FindBy(id = "Yellow")
    private WebElement yellowRadio;

    @FindBy(id = "Pasta")
    private WebElement pastaCheckbox;

    @FindBy(id = "Pizza")
    private WebElement pizzaCheckbox;

    @FindBy(id = "Burger")
    private WebElement burgerCheckbox;

    @FindBy(id = "country")
    private WebElement countryDropdown;


    // Fill all fields and submit
    public void validSubmit() throws IOException {

        nameField.sendKeys("Test User");
        emailField.sendKeys("user@example.com");
        contactField.sendKeys("8801712345678");

        // Date select
        ((JavascriptExecutor) driver).executeScript(
                "Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value')"
                + ".set.call(arguments[0], '2026-12-26');"
                + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));"
                + "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                dateField);
        Assert.assertEquals(dateField.getAttribute("value"), "2026-12-26");

        // File upload
        File file = File.createTempFile("upload", ".txt");
        file.deleteOnExit();
        fileField.sendKeys(file.getAbsolutePath());

        verifyRadioSingleSelect();
        selectMultipleFood();

        new Select(countryDropdown).selectByValue("Bangladesh");

        scrollAndClick(submitBtn);

        Assert.assertTrue(driver.findElements(
                By.xpath("//p[contains(.,'is a required field')]")).isEmpty(),
                "Required field error ache");
    }


    // Radio: 
    private void verifyRadioSingleSelect() {
        List<WebElement> radios = List.of(redRadio, greenRadio, blueRadio, yellowRadio);

        for (WebElement radio : radios) {
            scrollAndClick(radio);
        }

        long selected = radios.stream().filter(WebElement::isSelected).count();
        Assert.assertEquals(selected, 1L, "Multiple radio select hoise");
        Assert.assertTrue(yellowRadio.isSelected(), "Last radio select hoy nai");
    }


    // Checkbox: multiple select
    private void selectMultipleFood() {
        for (WebElement box : List.of(pastaCheckbox, pizzaCheckbox, burgerCheckbox)) {
            scrollAndClick(box);
            Assert.assertTrue(box.isSelected(), "Checkbox select hoy nai");
        }
    }


    private void scrollAndClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }


    // Open Form Submission Page
    public void openFormSubmission() {
        wait.until(ExpectedConditions.elementToBeClickable(formSubmissionMenu)).click();
        wait.until(ExpectedConditions.visibilityOf(nameField));
    }


    // Submit with Empty Fields
    public void emptyFieldSubmit() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", submitBtn);
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();

        verifyMessage(nameRequiredMessage, "Name is a required field");
        verifyMessage(emailRequiredMessage, "Email is a required field");
        verifyMessage(contactRequiredMessage, "Contact is a required field");
        verifyMessage(fileRequiredMessage, "Upload File is a required field");
        verifyMessage(colorRequiredMessage, "Color is a required field");
        verifyMessage(foodRequiredMessage, "Food is a required field");
        verifyMessage(countryRequiredMessage, "Country is a required field");
    }


    // Verify Error Message
    private void verifyMessage(WebElement element, String expected) {
        wait.until(ExpectedConditions.visibilityOf(element));
        Assert.assertEquals(element.getText(), expected, "Error message does not match");
    }
}