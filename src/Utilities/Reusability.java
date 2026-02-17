package Utilities;

import java.io.File;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.reporters.Files;

public class Reusability {
	public static void capturesScreenshot(WebDriver driver,String screenShotName ) {
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source,new File("./ScreenShots/EasyCalculation_" + screenShotName+getCurrentDateTime()+ ".png"));
			System.out.println("Captured Screenshot - By Selenium WebDriver");
			
		}catch (Exception e){
			System.out.println("Exception while Taking Screen Shots : " + e.getMessage() );
			
			
		}
	}
	public static String getCurrentDateTime() {
		DateFormat customFormat = new SimpleDateFormat("MM_dd_yyyy_HH_mm_ss");
		Date currentDate = new Date(0);
		return customFormat.format(currentDate);
		}

}
