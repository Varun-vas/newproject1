package Day25;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		//driver.switchTo().alert().accept();
		
		//Alert box=driver.switchTo().alert();
		Alert box=mywait.until(ExpectedConditions.alertIsPresent());
		System.out.println(box.getText());
		//box.accept();                        //use this for ok
		box.dismiss();                       //use this for cancel
		

	}

}
