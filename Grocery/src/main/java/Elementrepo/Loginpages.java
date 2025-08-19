package Elementrepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpages {
	
	WebDriver driver;
	
	public Loginpages(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(xpath="//input[@name'username']")
	WebElement userNameField;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement passWordField;
	
	@FindBy(xpath="//button[text()=Sign in']")
	WebElement SignInButton;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	
	WebElement errormessage;
	
	public void Login(String Username,String password)
	{
		userNameField.sendKeys(Username);
		passWordField.sendKeys(password);
		SignInButton.click();
		
	}
	

}
