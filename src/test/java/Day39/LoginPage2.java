package Day39;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2
{
	public WebDriver driver;
	
	//constructor
	 LoginPage2(WebDriver driver)
	 {
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }
		
	//Web Element locators+identification
	 @FindBy(xpath="//img[@alt='company-branding']") WebElement imglogo;
	 @FindBy(name="username") WebElement textname;
	 @FindBy(css="input[placeholder='Password']") WebElement textpassword;
	 @FindBy(xpath="//button[normalize-space()='Login']") WebElement submit;
	 
		
	
	//Action Methods
	public void setUserName(String username)
	{
		textname.sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		textpassword.sendKeys(password);
	}
	
	public void clickBtn()
	{
		submit.click();
	}
	
	public boolean checklogo()
	{
		boolean status=imglogo.isDisplayed();
		return status;
	}
	
	

}
