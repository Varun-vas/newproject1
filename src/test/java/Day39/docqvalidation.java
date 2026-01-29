package Day39;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class docqvalidation {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://docq.scalong.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("manikv@ibosstech-us.com");
        		 
		  System.out.println("email is provided");
	
		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Test@1234");

		 System.out.println("password is provided");
		 Thread.sleep(3000);
		 
		 
          driver.findElement(By.xpath("//button[@type='submit']")).click();
     
     
	      Thread.sleep(5000);
	      System.out.println("submit button is clicked");
	 try {
         // Navigate to chat
         WebElement chatIcon = driver.findElement(By.xpath("//a[@title='Chat']//*[name()='svg']"));
         if (chatIcon.isDisplayed()) {
             chatIcon.click();
             
             System.out.println(chatIcon.isDisplayed() + "   chat button is clicked");
             Thread.sleep(5000);
             
         } else {
             System.out.println("Chat icon not found!");
             driver.quit();
             return;
         }

         // Ask a question
         WebElement chatInput = driver.findElement(By.xpath("//textarea[@placeholder='What would you like to ask?']"));
         if (chatInput.isDisplayed() && chatInput.isEnabled()) {
             chatInput.sendKeys("What is HYVS?");
             System.out.println(chatInput.isDisplayed()+ "   question is asked");
             Thread.sleep(2000);
             
             
         } else {
             System.out.println("Chat input field is not available!");
             driver.quit();
             return;
         }

         // Submit question
         WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']//*[name()='svg']"));
         if (submitButton.isDisplayed()) {
             submitButton.click();
             
             System.out.println(submitButton.isDisplayed()+ "   submit button is clicked");
             Thread.sleep(20000);
             
             // verify if answer is populating
             WebElement varAnswers = driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/div[2]/div[1]/div/div[2]/div"));
             String varText = varAnswers.getText();
           //  System.out.println(varAnswers.getText());
             if (varText.contains("HYVS") && varText.contains("manik") && varText.contains("Vehicle"))
             System.out.println("Bot is providing the answer");
             else
            	 System.out.println("Bot is not providing the answer");
           
             
             
         } else {
             System.out.println("Submit button not found!");
             driver.quit();
             return;
             
         }
         
     
       

         // Click Like button
         WebElement likeButton = driver.findElement(By.xpath("//button[@title='Like']//*[name()='svg']"));
         if (likeButton.isDisplayed()) {
             likeButton.click();
             
             System.out.println(likeButton.isDisplayed()  +"   feedback is provided");
             Thread.sleep(5000);
             
         } else {
             System.out.println("Like button not found!");
         }

         // Click Regenerate button
         WebElement regenerateButton = driver.findElement(By.xpath("//button[@title='Regenerate']//*[name()='svg']"));
         if (regenerateButton.isDisplayed()) {
             regenerateButton.click();
             
             System.out.println(regenerateButton.isDisplayed()  +"   message regenerated");
             Thread.sleep(5000);
             
         } else {
             System.out.println("Regenerate button not found!");
         }

         /*// Click on Mindmap
         WebElement mindmapButton = driver.findElement(By.xpath("//button[@title='Mindmap']//*[name()='svg']"));
         if (mindmapButton.isDisplayed()) {
             mindmapButton.click();
             Thread.sleep(10000);
         } else {
             System.out.println("Mindmap button not found!");
         }
         
         driver.findElement(By.xpath("/html/body/div[4]/button/svg")).click();

        /* // Store parent window handle
         String parentWindow = driver.getWindowHandle();
         Set<String> windowHandles = driver.getWindowHandles();
         Iterator<String> iterator = windowHandles.iterator();

         // Switch to child window (if exists)
         if (windowHandles.size() > 1) {
             iterator.next(); // Skip parent
             String childWindow = iterator.next();
             driver.switchTo().window(childWindow);
             System.out.println("Window handle size " + windowHandles.size());
             // Close the pop-up
             WebElement closePopup = driver.findElement(By.xpath("//*[@id=\"radix-:r4h:\"]/button/svg"));
             /html/body/div[4]/button/svg
             if (closePopup.isDisplayed()) {
                 closePopup.click();
                 Thread.sleep(10000);
             } else {
                 System.out.println("Popup close button not found!");
             }

             // Switch back to parent window
             driver.switchTo().window(parentWindow);
         } else {
             System.out.println("No child window detected!");
         }*/

         // Navigate to User Management
         WebElement userManagement = driver.findElement(By.xpath("//a[@title='User Management']//*[name()='svg']"));
         if (userManagement.isDisplayed()) {
             userManagement.click();             
             System.out.println(userManagement.isDisplayed()  +"   user page has come");
             Thread.sleep(2000);
             
             // verify that user Management page displayed
             //if user management title displayed
             //print - User Managment page displayed
             //else
            	// print - User Managment page not displayed
             
             WebElement userPage = driver.findElement(By.xpath("/html/body/main/div/h1"));
             String UM = userPage.getText();
             if
             (UM.contains("User Management"))
             System.out.println("User management page is populating successfully");
             
             else
             System.out.println("User management page is not populating successfully");
            	 
     
         } else {
             System.out.println("User Management button not found!");
         }

         // Navigate to Knowledge Management
         WebElement knowledgeManagement = driver.findElement(By.xpath("//a[@title='Knowledge Management']//*[name()='svg']"));
         if (knowledgeManagement.isDisplayed()) {
             knowledgeManagement.click();
             
             System.out.println(knowledgeManagement.isDisplayed() +"   knowledge page has come");
             Thread.sleep(2000);
             
             WebElement knowledgePage = driver.findElement(By.xpath("/html/body/main/div/div[1]/h1"));
             String KM = knowledgePage.getText();
             if
             (KM.contains("Knowledge Management"))
             System.out.println("Knowledge management page is populating");
             
             else
             System.out.println("Knowledge management page is not populating");
             
         } else {
             System.out.println("Knowledge Management button not found!");
         }

         // Navigate to Feedback Page
         WebElement feedbackPage = driver.findElement(By.xpath("//div[@class='relative w-6 h-6 right-1 w-6 h-6']//*[name()='svg']"));
         if (feedbackPage.isDisplayed()) {
             feedbackPage.click();
             
             System.out.println(feedbackPage.isDisplayed() +"   feedback page has come");
             Thread.sleep(2000);
             
             WebElement feedPage = driver.findElement(By.xpath("/html/body/main/div/h1"));
             String FB = feedPage.getText();
             if
             (FB.contains("Feedback Management"))
             System.out.println("Feedback management page is populating");
             
             else
             System.out.println("Feedback management page is not populating");
             
             
         } else {
             System.out.println("Feedback page button not found!");
         }

         // Click to logout
         WebElement logoutIcon = driver.findElement(By.xpath("//span[@class='flex h-full w-full items-center justify-center rounded-full bg-orange-400 text-white text-xl font-bold']"));
         if (logoutIcon.isDisplayed()) {
             logoutIcon.click();
             System.out.println(logoutIcon.isDisplayed() +"   logout is clicked");
             Thread.sleep(1000);
         } else {
             System.out.println("Logout icon not found!");
             driver.quit();
             return;
         }

         // Confirm logout
         WebElement confirmLogout = driver.findElement(By.xpath("//button[@class='flex items-center gap-2 text-red-500 hover:text-red-600']"));
         if (confirmLogout.isDisplayed()) {
             confirmLogout.click();
             Thread.sleep(1000);
             
         } else {
             System.out.println("Confirm Logout button not found!");
         }

     } catch (Exception e) {
         System.out.println("Exception Occurred: " + e.getMessage());
     } finally {
         driver.close();
         driver.quit();
     }
 }

    }

