package Day19;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorsDemo {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();

		// css with tag and id
		//driver.findElement(By.cssSelector("input#input-quantity")).sendKeys("1");
		//driver.findElement(By.cssSelector("#input-quantity")).sendKeys("iphone");
		
		//tag and class
		//driver.findElement(By.cssSelector("input.form-control")).sendKeys("iphone");
		//driver.findElement(By.cssSelector(".form-control")).sendKeys("iphone");
		
		//tag and attribute
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("iphone");
		
		
	}

}
