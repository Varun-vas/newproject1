package Day26;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow {

	@SuppressWarnings("null")
	public static void main(String[] args) throws InterruptedException, AWTException {
	
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		/*try {
            // Open the website and maximize the window
            driver.get("https://www.astrosukh.com/");
            driver.manage().window().maximize();
            Thread.sleep(5000);
 
            // Click on the Login button
            driver.findElement(By.xpath("//a[@class='nav-link hover:text-purple-400']")).click();
            Thread.sleep(5000); // Wait for the new window to load
 
            // Switch to the new window
            for (String windowHandle : driver.getWindowHandles()) {
                driver.switchTo().window(windowHandle);
            }
 
            // Enter the email
            driver.findElement(By.id("identifierId")).sendKeys("testmanik10@gmail.com");
            Thread.sleep(5000);
            driver.findElement(By.xpath("//span[text()='Next']")).click();
            Thread.sleep(5000); // Wait for the password field to appear
 
           // driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[2]/div/div/div[1]/form/span/section[2]/div/div/div[1]/div[1]/div/div/div/div/div[1]/div/div[1]/input")).sendKeys("Test@123");
           // Thread.sleep(4000);
 
            
            // Enter the password
            driver.findElement(By.name("Passwd")).sendKeys("Test@123");
            driver.findElement(By.xpath("//span[text()='Next']")).click();
            Thread.sleep(5000); // Wait for login to complete
		
		  } finally {
	            // Quit the browser
	            driver.quit();
            
		  }*/
		
		
		 {
            // Open the website and maximize the window
            driver.get("https://docq.scalong.com/");
            driver.manage().window().maximize();
            Thread.sleep(3000);
            
            driver.findElement(By.xpath("//input[@id='email']")).sendKeys("manikv@ibosstech-us.com");
   		 
   		 Thread.sleep(3000);
   		 
   		 driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Test@123");
   		 Thread.sleep(3000);
   		 
         driver.findElement(By.xpath("//button[@type='submit']")).click();
		 Thread.sleep(5000);
		
          driver.findElement(By.xpath("//a[@title='Chat']//*[name()='svg']")).click();
		 Thread.sleep(5000);
		
		 driver.findElement(By.xpath("//textarea[@placeholder='What would you like to ask?']")).sendKeys("what is hyvs?");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("//button[@type='submit']//*[name()='svg']")).click();
		 Thread.sleep(20000);
		 
		 //Verify bot answer
		 // get the answer from the screen into variable - getAnswer
		 // if getAnswer count > 50
		 // message - "Chat window is providing answer"
		// Reproduce - Need to check if answer not providing
		
		 
		 //Click to logout
		 driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center rounded-full bg-orange-400 text-white text-xl font-bold']")).click();
			Thread.sleep(2000); 
			
			driver.findElement(By.xpath("//button[@class='flex items-center gap-2 text-red-500 hover:text-red-600']")).click();
			 Thread.sleep(2000);
			
			 
			driver.close();
			driver.quit();
		 
		 }
		
		
		
		
		
		
		
		
		
		
		
		/*driver.get("https://extractq.scalong.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		 driver.findElement(By.xpath("//input[@id='text_input_1']")).sendKeys("admin");
		 
		 Thread.sleep(5000);
		 
		 driver.findElement(By.xpath("//input[@id='text_input_2']")).sendKeys("abccba");
		 
		 Thread.sleep(5000);
		 
		 driver.findElement(By.xpath("//p[normalize-space()='Login']")).click();
		 
		 Thread.sleep(5000);
		 
		 //driver.findElement(By.xpath("//button[normalize-space()='Browse files']")).click();
		
		 Robot robot = new Robot();
		 
		 StringSelection filePath = new StringSelection("C:\\Users\\manik.vasudev\\Downloads\\96a9a8115fcb_course_completion_certificate.pdf");
	     Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
	        
	     robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_ENTER);
	        robot.keyRelease(KeyEvent.VK_ENTER);
	        
	        
	        
		// driver.findElement(By.xpath("//button[normalize-space()='Browse files']")).click();
		  
		   //driver.findElement(By.xpath("//input[@type='file']"));
		//uploadElement.sendKeys("C:\\Users\\manik.vasudev\\Downloads\\96a9a8115fcb_course_completion_certificate.pdf");
		 //Thread.sleep(5000);
		 
		// driver.findElement(By.id("uploadButton")).click();
		 
		// driver.findElement(By.xpath("//p[normalize-space()='Logout']")).click();
		//Thread.sleep(5000); 
		 
		//driver.close();
		//driver.quit();
		
		
		
		/*driver.get("https://www.astrosukh.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		
		 driver.findElement(By.xpath("//a[@class='nav-link hover:text-purple-400']")).click();
		
		 String mainWindowHandle = driver.getWindowHandle();

         // Wait for the new window/tab to open
         Thread.sleep(2000); // Replace with explicit waits for better handling

         // Get all window handles
         Set<String> allWindowHandles = driver.getWindowHandles();

         // Switch to the login window
         for (String handle : allWindowHandles) {
             if (!handle.equals(mainWindowHandle)) {
                 driver.switchTo().window(handle);
                 System.out.println(handle);
                 break;
             }
         }
		 
		 //WebElement usernameField = driver.findElement(By.id(""));
		 //usernameField.sendKeys("testmanik10@gmail.com");
		
		
		 
		/*driver.get("https://dataq.scalong.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		
		driver.get("https://zoe.allstatefs.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		
		driver.get("https://pbgai.scalong.com/");
		driver.manage().window().maximize();
		Thread.sleep(1500);
		
		driver.close();
		driver.quit();*/

		
		//driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		
		//Set<String> IDs=driver.getWindowHandles();
		/*List <String> IDslist=new ArrayList(IDs);
		String pwID=IDslist.get(0);
		String cwID=IDslist.get(1);
		
		
		driver.switchTo().window(cwID);
		driver.findElement(By.xpath("//div[@class='d-flex web-menu-btn']//li[1]//a[1]")).click();
		
		driver.switchTo().window(pwID);
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
		*/
		
		/*for(String newid:IDs)
		{
			String title=driver.switchTo().window(newid).getTitle();
			if(title.equals("OrangeHRM HR Software | OrangeHRM"))
			{
				driver.findElement(By.xpath("//div[@class='d-flex web-menu-btn']//li[1]//a[1]")).click();
			}
		}*/
		
		/*for(String newid:IDs)
		{
			String title=driver.switchTo().window(newid).getTitle();
			if(title.equals("OrangeHRM HR Software | OrangeHRM"))
			{
				driver.close();
			}
		} */
		
		
		

	}

}
