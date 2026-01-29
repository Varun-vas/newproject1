package Day30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InteractwithElementUsingJS {

	public static void main(String[] args) throws InterruptedException {
	
		
		    ChromeDriver driver=new ChromeDriver();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			driver.switchTo().frame(0);
			
			JavascriptExecutor js=(JavascriptExecutor)driver;
			
			
			//WebElement boxname=driver.findElement(By.id("name"));
			//js.executeScript("arguments[0].setAttribute('value', 'Manik')", boxname);
			
			WebElement radio=driver.findElement(By.id("RESULT_RadioButton-1_0"));
			js.executeScript("arguments[0].click();", radio);
			
			WebElement cb=driver.findElement(By.id("sunday"));
			js.executeScript("arguments[0].click();", cb);
			

	}

}
