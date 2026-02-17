package waits_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Utilities.Helper;
import Utilities.Reusability;

public class ExplicitsWaits {
	public WebDriver driver;
	
	@Test
	public void DemoImplicit() {
		driver = Helper.startBrowser("chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easycalculation.com");
		Reusability.capturesScreenshot(driver, "1. Launch Application - Take SS");
		driver.findElement(By.name("q")).sendKeys("Bangalore"+Keys.ENTER);
		Reusability.capturesScreenshot(driver, "2. Enter name - Take SS");
		
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement mylink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#']")));
		mylink.click();
		Reusability.capturesScreenshot(driver,"3. Launch Application - Take SS");
		
		driver.quit();
	}

}
