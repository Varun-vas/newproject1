package Day28;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {

	public static void main(String[] args) {
		
        ChromeDriver driver=new ChromeDriver();
		
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);     //switch to the frame
		
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("19/01/2024");
		
		String year="2024";
		String month="October";
		String date="4";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		while(true)
		{
			String mon=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String yr=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(mon.equals(month) && yr.equals(year))
			{
				break;
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //next button
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}                                                          
		
		 List<WebElement> alldate=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td"));
		 
		 for(WebElement dt:alldate)
		 {
			 if(dt.getText().equals(date))
			 {
				 dt.click();
				 break;
			 }
		 }
        
	}

}
