package Day24;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownWithoutSelectTag {

	public static void main(String[] args) {
        
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		
		List<WebElement>option=driver.findElements(By.xpath("//ul[contains(@class,multiselect)]//label"));
		
		System.out.println("Totla no of options:"+option.size());
		
		/*for(int i=0;i<option.size();i++)
		{
			System.out.println(option.get(i).getText());
		}*/
		
		/*for(int i=0;i<option.size();i++)
		{
			if(option.get(i).getText().equals("Java"))
			{
				option.get(i).click();
				break;
			}
		}*/
		
		/*for(int i=0;i<option.size();i++)
		{
			String tick=option.get(i).getText();
			if(tick.equals("Java") || tick.equals("Python"))
			{
				option.get(i).click();
			}
		}*/
		
		for(WebElement touch:option)
		{
			String tick=touch.getText();
			if(tick.equals("Java") || tick.equals("Python"))
			{
				touch.click();
			}
		}
		
		
		
		
		
		
		
		
		
	}

}
