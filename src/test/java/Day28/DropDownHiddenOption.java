package Day28;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownHiddenOption {

	public static void main(String[] args) {
	      
		 ChromeDriver driver=new ChromeDriver();
			
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
			driver.get("https://opensource-demo.orangehrmlive.com/");
			
			driver.manage().window().maximize();
			
			driver.findElement(By.name("username")).sendKeys("Admin");
			driver.findElement(By.name("password")).sendKeys("admin123");
			driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
			
			
			driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a")).click();
			driver.findElement(By.xpath("//div[6]//div[1]//div[2]//div[1]//div[1]//div[2]//i[1]")).click();
			
			List<WebElement>option=driver.findElements(By.xpath("//div[@role='listbox']//span"));
			for(WebElement opt:option)
			{
				//System.out.println(opt.getText());
				if(opt.getText().equals("Account Assistant"))
				{
					opt.click();
					break;
				}
			}
			driver.quit();

	}

}
