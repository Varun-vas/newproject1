package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//WebElement logo=driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[2]/div[1]/a/img"));
		//System.out.println("Display the status of logo"+logo.isDisplayed());
		
		//boolean status=driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[2]/div[1]/a/img")).isDisplayed();
		//System.out.println(status);
		
		//WebElement searchbox=driver.findElement(By.xpath("//*[@id=\"small-searchterms\"]"));
		//System.out.println("Display Status:"+searchbox.isDisplayed());
		//System.out.println("Enable Status:"+searchbox.isEnabled());
		
		WebElement malebutton=driver.findElement(By.xpath("//*[@id=\"gender-male\"]"));		
		WebElement femalebutton=driver.findElement(By.xpath("//*[@id=\"gender-female\"]"));
		
		//before selection
		System.out.println(malebutton.isSelected());
		System.out.println(femalebutton.isSelected());
		Thread.sleep(3000);
		
		//after selection of male 
		malebutton.click();
		System.out.println(malebutton.isSelected());
		System.out.println(femalebutton.isSelected());
		Thread.sleep(3000);
		
		
		femalebutton.click();
		System.out.println(malebutton.isSelected());
		System.out.println(femalebutton.isSelected());
		
		
		
		
		
		
		
		

	}

}
