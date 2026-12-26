package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DragAndDropPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Drag and Drop List']")
    private WebElement dragAndDropMenu;

    @FindBy(xpath = "//div[@draggable='true']")
    private WebElement dragBox;

    @FindBy(xpath = "//div[normalize-space()='Drop Here']")
    private WebElement dropBox;

    @FindBy(xpath = "//h3[normalize-space()='Dropped!']")
    private WebElement droppedHeading;

    @FindBy(xpath = "//h3[normalize-space()='Dropped!']/following-sibling::div")
    private WebElement droppedBox;

    @FindBy(xpath = "//div[@draggable='false' and normalize-space()='Drag Me']")
    private WebElement disabledDragBox;


    // Open Drag and Drop Page
    public void openDragAndDrop() {
        wait.until(ExpectedConditions.elementToBeClickable(dragAndDropMenu)).click();
        wait.until(ExpectedConditions.visibilityOf(dragBox));
    }


    // Drag and Drop
    public void dragAndDrop() {
        wait.until(ExpectedConditions.visibilityOf(dropBox));

        ((JavascriptExecutor) driver).executeAsyncScript(
                "const [source, target, done] = arguments;"
                + "const data = new DataTransfer();"
                + "const fire = (el, type) => el.dispatchEvent("
                + "  new DragEvent(type, {bubbles: true, cancelable: true, dataTransfer: data}));"
                + "const pause = () => new Promise(r => setTimeout(r, 200));"
                + "(async () => {"
                + "  fire(source, 'dragstart'); await pause();"
                + "  fire(target, 'dragenter'); fire(target, 'dragover'); await pause();"
                + "  fire(target, 'drop'); fire(source, 'dragend');"
                + "  done();"
                + "})();",
                dragBox, dropBox);

        wait.until(ExpectedConditions.visibilityOf(droppedHeading));
        Assert.assertEquals(droppedHeading.getText(), "Dropped!",
                "Drop message does not match");

        Assert.assertTrue(droppedBox.isDisplayed(),
                "Dropped box is not displayed");

        wait.until(ExpectedConditions.visibilityOf(disabledDragBox));
        Assert.assertTrue(disabledDragBox.isDisplayed(),
                "Source box is still draggable");
    }
}