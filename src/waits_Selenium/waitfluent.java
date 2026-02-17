package waits_Selenium;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import Utilities.Helper;

public class waitfluent {
	
	public static void main(String[] args) {
		WebDriver driver = Helper.startBrowser("chrome");
		driver.get("http://seleniumpractice.blogspot.com/2026/08/how-to-use-explicit-wait-in-selenium.html");
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(30));
		wait.pollingEvery(Duration.ofMillis(5));
		wait.ignoring(NoSuchElementException.class);
		
		WebElement ele = wait.until(new Function<WebDriver,WebElement>(){
			public WebElement apply (WebDriver ldriver) {
				WebElement element = ldriver.findElement(By.xpath("//p[@id='demo']"));
				String eleText = element.getText();
			
			
			
			if(eleText.equalsIgnoreCase("WebDriver"))
			{
				System.out.println("Text found");
				return element;
			
			}else {
				System.out.println("Still waiting - current text is"+eleText);
				return null;
			}
			System.out.println("Element is Display Status"+ ele.isDisplayed());
		}
		}
	
	}

}
