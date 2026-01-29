package Day39;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest
{
	WebDriver driver;
	//LoginPage lp;
	LoginPage2 lp;
	@BeforeClass
	void setup() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
	}
	
	@Test(priority=1)
	void testLogo()
	{
		//lp=new LoginPage(driver);
		lp=new LoginPage2(driver);
		Assert.assertEquals(lp.checklogo(), true);
	}
	
		
@Test(priority=2)
void testlogin()
  {
	lp.setUserName("Admin");
	lp.setPassword("admin123");
	lp.clickBtn();
	
	Assert.assertEquals(driver.getTitle(),"OrangeHRM");
  }


@AfterClass
void down()
{
	driver.quit();
}



}
