package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

@Test (priority = 2)
public class registration {
	
	public void registratioN() throws InterruptedException {
		WebDriver  driver = new ChromeDriver(); {
			
			driver.manage().window().maximize();
			driver.navigate().to("https://practice.qabrains.com/");
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.findElement(By.xpath("//span[normalize-space()='Registration']")).click();
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Meem");
			
			Select chooseValue = new Select(driver.findElement(By.xpath("//select[@id='country']")));
			chooseValue.selectByVisibleText("Bangladesh");
			
			Select chooseAccount = new Select(driver.findElement(By.xpath("//select[@id='account']")));
			chooseAccount.selectByVisibleText("Engineer");
			
			driver.findElement(By.xpath("//input[@id='email']")).sendKeys("meem234@gmail.com");
			
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("234t4322");
			
			driver.findElement(By.xpath("//input[@id='confirm_password']")).sendKeys("234t4322");
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(3000);
			String text = driver.findElement(By.xpath("//p[@class='text-[16px]']")).getText();
			Thread.sleep(5000);
			System.out.println("Finding:" + text);
			
	}

	}


	@Test (priority = 1)
	public void registrationInvalid() throws InterruptedException{
		
		WebDriver  driver = new ChromeDriver(); {
			
			driver.manage().window().maximize();
			driver.navigate().to("https://practice.qabrains.com/");
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.findElement(By.xpath("//span[normalize-space()='Registration']")).click();
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Meem");
			
			Select chooseValue = new Select(driver.findElement(By.xpath("//select[@id='country']")));
			chooseValue.selectByVisibleText("Bangladesh");
			
			Select chooseAccount = new Select(driver.findElement(By.xpath("//select[@id='account']")));
			chooseAccount.selectByVisibleText("Engineer");
			
			driver.findElement(By.xpath("//input[@id='email']")).sendKeys("meem234");
			
			driver.findElement(By.xpath("//input[@id='password']")).sendKeys("234t4322");
			
			driver.findElement(By.xpath("//input[@id='confirm_password']")).sendKeys("234t4322");
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(3000);
			driver.quit();
		}

	}

}

