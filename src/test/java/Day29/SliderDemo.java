package Day29;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		
        ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
		//WebElement min=driver.findElement(By.xpath("//span[1]"));
		//System.out.println("The location of a slider is:"+ min.getLocation());
		//act.dragAndDropBy(min,100, 250).perform();
		
		//System.out.println("The location of a slider after moving:"+ min.getLocation());
		
		WebElement max=driver.findElement(By.xpath("//span[2]"));
		System.out.println("The location of a slider is:"+ max.getLocation());
		act.dragAndDropBy(max, -354, 250).perform();
		System.out.println("The location of a slider after moving:"+ max.getLocation());
		
		

	}

}
