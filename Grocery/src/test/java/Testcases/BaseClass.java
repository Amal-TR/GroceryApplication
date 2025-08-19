package Testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;

public class BaseClass {
	WebDriver driver;
	Properties pro;
	
	
	@BeforeTest
	public void beforeTest() throws IOException{
		pro=new Properties();
		String filePath=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
		FileInputStream fc=new FileInputStream(filePath);
		pro.load(fc);
		System.out.println("Page loaded from here ");
	}
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void beforeMethod(String browserName) throws IOException {
		
		if (browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}

		else if (browserName.equals("edge")) {
			driver = new EdgeDriver();
		}
        // driver.get("https://groceryapp.uniqassosiates.com/admin/login");

		 driver.get(pro.getProperty("gro"));
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
         File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
 		 FileUtils.copyFile(screenshot, new File("login.png"));
 		 System.out.println("Screenshot");
		
	
	}
	
	
	
//  
//  @BeforeMethod
//  public void beforeMethod() throws IOException {
//	  driver = new ChromeDriver();
//      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
//      driver.get("https://groceryapp.uniqassosiates.com/admin/login");
//      File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		 FileUtils.copyFile(screenshot, new File("login.png"));
//		 System.out.println("Screenshot");
//
//  }

  @AfterMethod
  public void afterMethod() {
	 // driver.quit();
	  System.out.println("You quit");
	  
  }

}
