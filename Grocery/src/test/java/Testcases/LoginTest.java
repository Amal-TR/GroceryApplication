package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Elementrepo.Loginpages;

public class LoginTest extends BaseClass {
	Loginpages LP;
  @Test(priority = 1)
  public void login() {
//	  WebElement txtUsername=driver.findElement(By.xpath("//input[@name='username']"));
//		txtUsername.sendKeys("admin");
//		WebElement txtPass=driver.findElement(By.xpath("//input[@name='password']"));
//		txtPass.sendKeys("admin");
//		WebElement txtSign=driver.findElement(By.xpath("//button[text()='Sign In']"));
//		txtSign.click();
//		String output= driver.findElement(By.xpath("//div[h5/i[@class='icon fas fa-ban']]")).getText();
//		System.out.println("output="+output);
//		String Rem= driver.findElement(By.xpath("//label[@for='remember']")).getText();
//		System.out.println("text ="+Rem);
	 
//	  
	 
	  LP=new Loginpages(driver);
	  LP.Login("admin", "admin");
	  
  }
 
	
		@Test(priority = 2)
		public void Invalidcreds()
		{
			 WebElement txtUsername=driver.findElement(By.xpath("//input[@name='username']"));
				txtUsername.sendKeys("Amal T R");
				WebElement txtPass=driver.findElement(By.xpath("//input[@name='password']"));
				txtPass.sendKeys("Password");
				WebElement txtSign=driver.findElement(By.xpath("//button[text()='Sign In']"));
				txtSign.click();
//				String output= driver.findElement(By.xpath("//div[h5/i[@class='icon fas fa-ban']]")).getText();
//				System.out.println("output="+output);
//				String Rem= driver.findElement(By.xpath("//label[@for='remember']")).getText();
//				System.out.println("text ="+Rem);	
//			
		}
  
}



