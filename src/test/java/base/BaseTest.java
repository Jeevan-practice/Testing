package base;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	public static WebDriver driver;
	@BeforeMethod
	public void  setup() {
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
	}
	
	@AfterMethod
//	public void close()
//	{
//		driver.quit();
////	}
	public void tearDown(ITestResult result) throws IOException {
		if(result.getStatus()== ITestResult.FAILURE) {
			TakesScreenshot ts= (TakesScreenshot) driver;
			File src= ts.getScreenshotAs(OutputType.FILE);
			File dest= new File("Screenshots/"+result.getName()+".png");
			Files.copy(src.toPath(),dest.toPath());
			
		
		}
		driver.quit();
		
	}
//	

}
