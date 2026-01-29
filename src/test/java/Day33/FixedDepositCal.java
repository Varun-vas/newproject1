package Day33;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;


public class FixedDepositCal {

	public static void main(String[] args) {
		
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver=new ChromeDriver();
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("");
		
		
		
		

	}

}
