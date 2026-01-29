package Day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationTable {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver=new ChromeDriver();
		
		
		driver.get("https://demo.opencart.com/admin/index.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//login
		WebElement username=driver.findElement(By.id("input-username"));
		username.clear();
		username.sendKeys("demo");
		
		WebElement password=driver.findElement(By.id("input-password"));
		password.clear();
		password.sendKeys("demo");
		
		driver.findElement(By.xpath("//*[@id=\"form-login\"]/div[3]/button")).click();
		
		if(driver.findElement(By.xpath("//*[@id=\"modal-security\"]/div/div/div[1]/button")).isDisplayed())
		{
			driver.findElement(By.xpath("//*[@id=\"modal-security\"]/div/div/div[1]/button")).click();
		}
		
		//customer
		driver.findElement(By.xpath("//*[@id=\"menu-customer\"]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"collapse-5\"]/li[1]/a")).click();
		
		String text=driver.findElement(By.xpath("//div[@class='col-sm-6 text-end']")).getText();
		
		int totalpages=Integer.parseInt(text.substring(text.indexOf("(")+1,text.indexOf("Pages")-1 ));
		System.out.println("Total no of pages:"+ totalpages);
		
		for(int p=1;p<=2;p++)         ////ul[@class='pagination']//li//*[text()="+p+"]
		{
			if(totalpages>1)
			{
				WebElement apage=driver.findElement(By.xpath("//body//div[@id='container']//div[@class='row']//div[@class='row']//li["+p+"]"));
				System.out.println("Active Page:"+apage.getText());
				apage.click();	
				Thread.sleep(2000);
			}       //*[@id="form-customer"]/div[2]/div[1]/ul/li[2]
			
			int rows=driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr")).size();
			System.out.println("No of Rows:"+rows);
			
			for(int r=1;r<=rows;r++)
			{
				String cname=driver.findElement(By.xpath("//*[@id=\"form-customer\"]/div[1]/table/tbody/tr["+r+"]/td[2]")).getText();
				String email=driver.findElement(By.xpath("//*[@id=\"form-customer\"]/div[1]/table/tbody/tr["+r+"]/td[3]")).getText();
				String cg=driver.findElement(By.xpath("//*[@id=\"form-customer\"]/div[1]/table/tbody/tr["+r+"]/td[4]")).getText();
				System.out.println(cname+"  "+email+"  "+cg);
			}			
			
		}
		driver.quit();
		
		

	}

}
