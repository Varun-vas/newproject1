package Day22;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		System.out.println("Title of the web pge"+driver.getTitle());
		System.out.println("Current URL"+driver.getCurrentUrl());
		
		/*System.out.println("Page Source........");
		//System.out.println(driver.getPageSource());
		String ps=driver.getPageSource();
		System.out.println(ps.contains("html"));*/

		//System.out.println(driver.getWindowHandle());    //329BD90FAB8424B93201455B2BC14D51   //3E493EEE404BA0FECA2C173192E9E9A8
		Thread.sleep(4000);
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set<String> windowid=driver.getWindowHandles();
		for(String winid:windowid)
		{
			System.out.println(winid);        //5C935A5580DB385A1B1545A03F2F38C5	17D1CDBA7E516A244DD26FE5E26D1D6F
		}
		
		
	}

}
