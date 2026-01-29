package Day24;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		//driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("")).click();
		WebElement countele=driver.findElement(By.xpath("//select[@id='country-list']"));
		Select drop=new Select(countele);
		
		//selecting an option
		//drop.selectByVisibleText("France");
		//drop.selectByValue("4");
		//drop.selectByIndex(3);
		
		//total no of option in dropdown
		List<WebElement> option=drop.getOptions();
		System.out.println("total no of option:"+option.size());
		
		/*for(int i=0;i<option.size();i++)
		{
			System.out.println(option.get(i).getText());
		}*/
		
		for(WebElement op:option)
		{
			System.out.println(op.getText());
		}
		
		
		
	}

}
