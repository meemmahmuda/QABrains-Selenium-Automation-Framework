package Practice;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test
public class KEYBOARDaction {
	WebDriver  driver = new ChromeDriver(); {
		
		driver.manage().window().maximize();
		driver.navigate().to("https://the-internet.herokuapp.com/key_presses?");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//input[@id='target']")).sendKeys("abc");
		
		driver.findElement(By.xpath("//input[@id='target']")).sendKeys(Keys.TAB);
	}
}