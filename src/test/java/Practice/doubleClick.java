package Practice;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

@Test
public class doubleClick {
	WebDriver  driver = new ChromeDriver(); {
		
	driver.manage().window().maximize();
	driver.navigate().to("https://demoqa.com/buttons");
	try {
		Thread.sleep(5000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
		Actions actions = new Actions(driver);
		actions.doubleClick(driver.findElement(By.xpath("//button[@id='doubleClickBtn']"))).perform();	
		actions.contextClick(driver.findElement(By.id("rightClickBtn"))).perform();
	}
}
