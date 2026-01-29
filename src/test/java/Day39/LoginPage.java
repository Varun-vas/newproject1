package Day39;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage
{
	public WebDriver driver;
	
	//constructor
	 LoginPage(WebDriver driver)
	 {
		 this.driver=driver;
	 }
		
	//locators
	By logoimg=By.xpath("//img[@alt='company-branding']");
	By textname=By.name("username");
	By textpassword=By.cssSelector("input[placeholder='Password']");
	By submitbtn=By.xpath("//button[normalize-space()='Login']");
		
	
	//Action Methods
	public void setUserName(String username)
	{
		driver.findElement(textname).sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		driver.findElement(textpassword).sendKeys(password);
	}
	
	public void clickBtn()
	{
		driver.findElement(submitbtn).click();
	}
	
	public boolean checklogo()
	{
		boolean status=driver.findElement(logoimg).isDisplayed();
		return status;
	}
	
	

}
