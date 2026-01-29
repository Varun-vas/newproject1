package Day18;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo2 {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		
		// open url
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		// finding no sliders on homepage
		List<WebElement> sliders=driver.findElements(By.className("swiper-container"));
		System.out.println("Number of sliders:"+sliders.size());
		
		// finding no images on homepage
				List<WebElement> images=driver.findElements(By.tagName("img"));
				System.out.println("Number of images:"+images.size());
				
				// find total no of link
				List<WebElement> links=driver.findElements(By.tagName("a"));
				System.out.println("Number of links:"+links.size());
				
				driver.quit();

	}

}