package Day18;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo1 {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		
		// open url
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.findElement(By.name("search")).sendKeys("iphone");
		driver.findElement(By.xpath("//*[@id=\'search\']/span/button")).click();
		
		// linked text
		//driver.findElement(By.linkText("iPhone")).click();
		driver.findElement(By.partialLinkText("iPhone")).click();

	}

}