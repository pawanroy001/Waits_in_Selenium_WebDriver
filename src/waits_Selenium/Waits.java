package waits_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Utilities.Helper;
import Utilities.Reusability;

public class Waits {
	public WebDriver driver;
	
	@Test
	public void DemoImplicit() {
		driver = Helper.startBrowser("Edge");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com");
		Reusability.capturesScreenshot(driver, "1. Launch Application- TakeScreenShot");
		
		driver.findElement(By.name("q")).sendKeys("easemytrip"+Keys.ENTER);
		Reusability.capturesScreenshot(driver, "2.Enter UserName - Take SS");
		
		
	}
	
	

}
