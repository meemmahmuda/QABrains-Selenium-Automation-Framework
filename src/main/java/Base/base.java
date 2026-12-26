package Base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class base {

    protected WebDriver driver;
    protected String url = "https://practice.qabrains.com/";
    protected Properties dataProp;

    @BeforeMethod
    public void setUp() {

        // Open Chrome browser
        driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Load test data properties
        dataProp = new Properties();

        File datFile = new File(
                System.getProperty("user.dir")
                + "\\src\\main\\java\\utilities\\testData.properties"
        );

        try {
            FileInputStream fis = new FileInputStream(datFile);
            dataProp.load(fis);
            fis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Open website
        driver.get(url);

        // Set webpage zoom to 60%
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("document.body.style.zoom='60%'");

        // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

 
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                captureScreenshot(result.getTestClass().getRealClass().getSimpleName()
                        + "_" + result.getName());
            }
            driver.quit();
        }
    }

    // Capture Screenshot
    public String captureScreenshot(String testName) {

        File srcScreenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String folderPath = System.getProperty("user.dir") + "\\Screenshot";

        String destinationPath = folderPath + "\\" + testName + ".png";

        try {

            File screenshotFolder = new File(folderPath);

            if (!screenshotFolder.exists()) {
                screenshotFolder.mkdirs();
            }

            FileHandler.copy(srcScreenshot, new File(destinationPath));

            System.out.println("Screenshot saved: " + destinationPath);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return destinationPath;
    }
}