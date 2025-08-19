package Testcases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class NewTest {
  @Test
  public void testmethod1() {
	  
	  System.out.println("test method 1");
	  
	  
  }
  @BeforeMethod
  public void beforeMethod() {
	  
	  System.out.println("beforemethod");
	  
	
			WebElement txtUsername=driver.findElement(By.xpath("//input[@name='username']"));
			txtUsername.sendKeys("Amal T R");
			WebElement txtPass=driver.findElement(By.xpath("//input[@name='password']"));
			txtPass.sendKeys("Password");
			
  }

  @AfterMethod
  public void afterMethod() {
	  
	  System.out.println("after method");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("before class");
  }

  @AfterClass
  public void afterClass() {
	  
	  System.out.println("after class");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("before test");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("after test");
  }

  @BeforeSuite
  public void beforeSuite() {
	  
	  System.out.println("before suit");
  }

  @AfterSuite
  public void afterSuite() {
	  
	  System.out.println("after suit"); 
	 
	
  }

}
