package Day25;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("selenium");
		Thread.sleep(4000);
		
		List<WebElement>list=driver.findElements(By.xpath("//div[contains(@class,'wM6W7d')]//span"));
		System.out.println("Count of list:"+list.size());
		
		/*for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i).getText());
		}*/
		
		for(int i=0;i<list.size();i++)
		{
			String text=list.get(i).getText();
			if(text.equals("selenium with java"))
			{
				list.get(i).click();
				break;
			}
		}
		

	}

}
