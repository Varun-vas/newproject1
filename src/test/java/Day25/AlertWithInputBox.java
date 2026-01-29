package Day25;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertWithInputBox {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
        WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		Alert box=driver.switchTo().alert();
		System.out.println(box.getText());
		
		box.sendKeys("Welcome");
		box.accept();
		//box.dismiss();
		
		String at=driver.findElement(By.xpath("//p[@id='result')]")).getText();
		String et="You entered: Welcome";
		
		if(at.equals(et))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
			 

	}

}
