package Day24;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//*[@id=\"exp-0\"]")).click();
		
		List<WebElement> checkbox=driver.findElements(By.xpath("//input[@name='tool' and @type='checkbox']"));
		System.out.println("Total number of checkbox:"+checkbox.size());
		
		/*for(int i=0;i<checkbox.size();i++)
		{
			checkbox.get(i).click();
		}*/
		
		/*for(WebElement tick:checkbox)
		{
			tick.click();
		}*/
		
		// select any no of checkbox
		/*for(int i=1;i<checkbox.size();i++)
		{
			checkbox.get(i).click();
		}*/
		
		//select first 2 box
		/*for(int i=0;i<2;i++)
		{
			checkbox.get(i).click();
		}*/
		
		//un tick the box
		for(int i=1;i<checkbox.size();i++)
         {
              checkbox.get(i).click();	
         }
		Thread.sleep(4000);
		
		/*for(int i=1;i<checkbox.size();i++)
        {
			if(checkbox.get(i).isSelected())
             {
				checkbox.get(i).click();	
             }
        }*/
		
		for(WebElement tick:checkbox)
		{
			if(tick.isSelected())
			{
				tick.click();
			}
		}
		
		
		
		
		
		
		

	}

}
