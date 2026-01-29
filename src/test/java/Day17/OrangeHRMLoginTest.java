package Day17;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMLoginTest {

	public static void main(String[] args) throws InterruptedException {
		
		//WebdriverManager.chromedriver().setup();
		
        //1) Launch Browser
        ChromeDriver driver=new ChromeDriver();
		//WebDriver driver=new ChromeDriver();
        
        //2) open url
        driver.get("https://opensource-demo.orangehrmlive.com/");
        
        driver.manage().window().maximize();
        Thread.sleep(5000);
        
        //3) provide user name admin
        driver.findElement(By.name("username")).sendKeys("Admin");
        
        //4) provide password
        driver.findElement(By.name("password")).sendKeys("admin");
        
        //5) click on the login button
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
        Thread.sleep(5000);
        
        //6) verify the title of the dashboard page
       /* String acttitle=driver.getTitle();
        String exptitle="OrangeHRM";
        
        if(acttitle.equals(exptitle))
        {
             System.out.println("Test passed");	
        }
        else
        {
        	System.out.println("Failed");
        }*/
        
        //validation after login for test pass and failed(use try and catch)
        String actlabel=null;
        try
        {
        actlabel=driver.findElement(By.xpath("//*[@id='app']/div[1]/div[1]/header/div[1]/div[1]/span/h6")).getText();
        }
        catch(NoSuchElementException e) {
        	actlabel="";
        }
        String explabel="Dashboard";
        if (actlabel.equals(explabel))
        {
        	System.out.println("Test passed");
        }
        else
        {
        	System.out.println("Test Failed");
        }
        //7) close Browser
         //driver.close();   
        //driver.quit();
        


	
        
        }

}
