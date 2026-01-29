package Day26;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleInnerFramesDemo {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		WebElement frm1=driver.findElement(By.xpath("/html/frameset/frame[1]"));
		driver.switchTo().frame(frm1);
		
		driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("12345");
		 
		driver.switchTo().defaultContent();
		WebElement frm3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frm3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("45678");
		
		driver.switchTo().frame(0);
		driver.findElement(By.cssSelector("#i5 > div.vd3tt > div")).click();
		

	}

}
