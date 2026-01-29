package Day31;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class CaptureScreenShot {

	public static void main(String[] args) throws IOException {
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//capture full page picture
		
		/*TakesScreenshot ts=(TakesScreenshot) driver;
		
		File src=ts.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Users\\manik.vasudev\\Documents\\Eclipse for java learning\\newproject\\Screenshot\\file.png");
		
	    Files.copy(src, trg);*/
		
		WebElement fp=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File src=fp.getScreenshotAs(OutputType.FILE);
		File trg=new File("C:\\Users\\manik.vasudev\\Documents\\Eclipse for java learning\\newproject\\Screenshot\\feature.png");
		
	    Files.copy(src, trg);
		
		
		
		
		
		

	}

}
