
package Day39;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class NewDocq {

    public static void main(String[] args) throws IOException, InterruptedException {

        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://docq-dev.scalong.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Create timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        // File path with timestamp
        String filePath = "C:\\Users\\manik.vasudev\\Desktop\\ExcelDownload\\TestResults_" + timestamp + ".xlsx";
        File file = new File(filePath);

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Test Results");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Scenario");
        headerRow.createCell(1).setCellValue("Status");
        headerRow.createCell(2).setCellValue("Message");

        int rowNum = 1;

        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("rajesh@accounts.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Gameover@1234");
        driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/form/div[2]/button")).click();
        Thread.sleep(15000);

        Row loginRow = sheet.createRow(rowNum++);
        loginRow.createCell(0).setCellValue("Login");
        loginRow.createCell(1).setCellValue("Passed");
        loginRow.createCell(2).setCellValue("Login Successful");

        /*driver.findElement(By.xpath("//button[normalize-space()='Generate User List Report']")).click();
        Thread.sleep(5000);
        Row Userlist = sheet.createRow(rowNum++);
        Userlist.createCell(0).setCellValue("User List");
        Userlist.createCell(1).setCellValue("Passed");
        Userlist.createCell(2).setCellValue("List generated Successful");

        driver.findElement(By.xpath("//button[normalize-space()='Generate Question Report']")).click();
        Thread.sleep(10000);
        Row QR = sheet.createRow(rowNum++);
        QR.createCell(0).setCellValue("question report");
        QR.createCell(1).setCellValue("Passed");
        QR.createCell(2).setCellValue("Question report generated Successful");

        driver.findElement(By.xpath("//button[normalize-space()='Generate Feedback Report']")).click();
        Thread.sleep(6000);
        Row FR = sheet.createRow(rowNum++);
        FR.createCell(0).setCellValue("feedback report");
        FR.createCell(1).setCellValue("Passed");
        FR.createCell(2).setCellValue("Feedback report generated Successful");*/

        /*WebElement chatIcon = driver.findElement(By.xpath("//a[@title='Chat']//*[name()='svg']"));
        if (chatIcon.isDisplayed()) {
            chatIcon.click();
            Thread.sleep(5000);

            WebElement chatInput = driver.findElement(By.xpath("//textarea[@placeholder='What would you like to ask?']"));
            chatInput.sendKeys("What is HYVS?");
            Thread.sleep(2000);

            WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']//*[name()='svg']"));
            if (submitButton.isDisplayed()) {
                submitButton.click();
                Thread.sleep(45000);

                WebElement varAnswers = driver.findElement(By.xpath("/html/body/div[1]/main/div/div[2]/div[1]/div/div/div[1]/div[2]/div/div[1]/div[2]/div[2]/div"));
                String varText = varAnswers.getText();

                Row chatRow = sheet.createRow(rowNum++);
                chatRow.createCell(0).setCellValue("Chat");

                if (varText.contains("HYVS") && varText.contains("Vehicle")) {
                    chatRow.createCell(1).setCellValue("Passed");
                    chatRow.createCell(2).setCellValue("Bot is providing the answer");
                } else {
                    chatRow.createCell(1).setCellValue("Failed");
                    chatRow.createCell(2).setCellValue("Bot is not providing the answer");
                }
            }
        } else {
            Row chatRow = sheet.createRow(rowNum++);
            chatRow.createCell(0).setCellValue("Chat");
            chatRow.createCell(1).setCellValue("Failed");
            chatRow.createCell(2).setCellValue("Chat icon not found");
        }*/
        
      //new folder creation
         driver.findElement(By.xpath("//button[@title='New Project']")).click();
         Thread.sleep(3000);
         
         Row CF = sheet.createRow(rowNum++);
         CF.createCell(0).setCellValue("Create folder");
         CF.createCell(1).setCellValue("Passed");
         CF.createCell(2).setCellValue("Box open successfully");
         
         // Folder name
         driver.findElement(By.xpath("//input[@id='folderName']")).sendKeys("folder12");
         Thread.sleep(3000);
         
         Row FM = sheet.createRow(rowNum++);
         FM.createCell(0).setCellValue("folder name");
         FM.createCell(1).setCellValue("Passed");
         FM.createCell(2).setCellValue("foldername added");
         
      // Custom instruction
         
         try { 
        	    driver.findElement(By.xpath("//textarea[@id='systemPrompt']"))
        	          .sendKeys("Add thank you in the end");
        	    Thread.sleep(3000);

        	    // Log success in Excel
        	    Row CI = sheet.createRow(rowNum++);
        	    CI.createCell(0).setCellValue("Custom instruction");
        	    CI.createCell(1).setCellValue("Passed");
        	    CI.createCell(2).setCellValue("Custom instruction written successfully");
        	} catch (Exception e) {
        	    // Log failure in Excel
        	    Row CI = sheet.createRow(rowNum++);
        	    CI.createCell(0).setCellValue("Custom instruction");
        	    CI.createCell(1).setCellValue("Failed");
        	    CI.createCell(2).setCellValue("Custom instruction is failed");
        	}

         
         //Click on Create folder button
         
         try {
        	 driver.findElement(By.xpath("//button[normalize-space()='Create Folder']")).click();
         Thread.sleep(5000);
         
         //log success in excel
         Row CFB = sheet.createRow(rowNum++);
         CFB.createCell(0).setCellValue("folder button");
         CFB.createCell(1).setCellValue("Passed");
         CFB.createCell(2).setCellValue("folder button clicked successfully");
         } catch (Exception e) {
     	    // Log failure in Excel
     	    Row CI = sheet.createRow(rowNum++);
     	    CI.createCell(0).setCellValue("folder button");
     	    CI.createCell(1).setCellValue("Failed");
     	    CI.createCell(2).setCellValue("folder button click is failed");
     	}
         
         
         
         // Click to expand folder
         
         driver.findElement(By.xpath("/html/body/div[1]/aside/div[3]/div/div/div/div[1]/div[4]/div[1]/div[1]")).click();
         Thread.sleep(3000);
         
         //Click on new chat in the folder + button
         
         driver.findElement(By.xpath("//button[contains(@class,'p-1.5 rounded-md bg-blue-600 hover:bg-blue-700 transition-colors z-50 visible')]")).click();
         Thread.sleep(3000);
         
         //new chat will open then click on it
         
        // driver.findElement(By.xpath("//div[contains(@class,'pr-2 ring-0')]//div//div[contains(@class,'h-10 overflow-visible flex items-center p-2 mr-2 rounded-lg cursor-pointer relative transition-colors duration-200')]")).click();
         //Thread.sleep(2000);
         
         //click on select tool on the chat page
         
         driver.findElement(By.xpath("//button[contains(@title,'Select a specific tool to use')]")).click();
         Thread.sleep(2000);
         
         //select the tool jira
         
        try {
         driver.findElement(By.xpath("//div[@class='pb-1']//div[4]")).click();
         Thread.sleep(4000);
         
         //log success in excel
         Row JT = sheet.createRow(rowNum++);
         JT.createCell(0).setCellValue("Jira tool");
         JT.createCell(1).setCellValue("Passed");
         JT.createCell(2).setCellValue("Jira tool selected successfully");
         } catch (Exception e) {
     	    // Log failure in Excel
     	    Row CI = sheet.createRow(rowNum++);
     	    CI.createCell(0).setCellValue("Jira tool");
     	    CI.createCell(1).setCellValue("Failed");
     	    CI.createCell(2).setCellValue("Jira tool click is failed");
     	}
         
         //Ask question bout jira ticket
         
         driver.findElement(By.xpath("//textarea[contains(@placeholder,'What would you like to ask?')]")).click();
         Thread.sleep(2000);
         
         driver.findElement(By.xpath("//textarea[contains(@placeholder,'What would you like to ask?')]")).sendKeys("Provide the status of Kmsaas 565?");
         Thread.sleep(2000);
         
         //click on submit button
        
         driver.findElement(By.xpath("//button[@type='submit']")).click();
         Thread.sleep(30000);
         
         
         // 3dot button click for edit and delete
         driver.findElement(By.xpath("/html/body/div[1]/aside/div[3]/div/div/div/div[1]/div[4]/div[1]/div[1]/div[2]/button[2]")).click();
         Thread.sleep(2000);
         
         Row Dot = sheet.createRow(rowNum++);
         Dot.createCell(0).setCellValue("Edit and Delete option");
         Dot.createCell(1).setCellValue("Passed");
         Dot.createCell(2).setCellValue("clicked successfully");
         
         
         // Delete folder
         try {
                driver.findElement(By.cssSelector("div[class='relative flex cursor-default select-none items-center gap-2 rounded-sm px-2 py-1.5 text-sm outline-none transition-colors focus:bg-accent data-[disabled]:pointer-events-none data-[disabled]:opacity-50 [&>svg]:size-4 [&>svg]:shrink-0 text-red-600 focus:text-red-600']")).click();
                Thread.sleep(3000);

               // Log success in Excel
               Row DF = sheet.createRow(rowNum++);
               DF.createCell(0).setCellValue("Delete folder");
               DF.createCell(1).setCellValue("Passed");
               DF.createCell(2).setCellValue("Folder deleted successfully");

        }     catch (Exception e) {
              // Log failure in Excel
              Row DF = sheet.createRow(rowNum++);
              DF.createCell(0).setCellValue("Delete folder");
              DF.createCell(1).setCellValue("Failed");
              DF.createCell(2).setCellValue("Folder deletion failed: " + e.getMessage());
        }

         
         //click confirm delete button
         
         driver.findElement(By.xpath("//button[normalize-space()='Delete Folder']")).click();
         Thread.sleep(2000);
         
         //click on new chat
         driver.findElement(By.xpath("//button[@title='New Chat']")).click();
         Thread.sleep(2000);
         
         Row NC = sheet.createRow(rowNum++);
         NC.createCell(0).setCellValue("New Chat");
         NC.createCell(1).setCellValue("Passed");
         NC.createCell(2).setCellValue("new chat created successfully");
         
         // General new chat click on prompt and ask question
         driver.findElement(By.xpath("//textarea[@placeholder='What would you like to ask?']")).sendKeys("What is testing?");
         Thread.sleep(2000);
         
         //click on submit button
         driver.findElement(By.xpath("//button[@type='submit']")).click();
         Thread.sleep(20000);         
         
         // User management
         driver.findElement(By.xpath("//div[@class='flex-shrink-0 p-2 pb-0 pt-3 ']//button[2]")).click();
         Thread.sleep(3000);
         
         Row UMT = sheet.createRow(rowNum++);
         UMT.createCell(0).setCellValue("User management");
         UMT.createCell(1).setCellValue("Passed");
         UMT.createCell(2).setCellValue("User management page populated successfully");
         
        //Click on add department role
         driver.findElement(By.xpath("//button[normalize-space()='Add Department']")).click();
         Thread.sleep(3000);
         
        
         //create role in UM
         Thread.sleep(2000);
         driver.findElement(By.id("name")).sendKeys("manik");
         Thread.sleep(5000);
         
         //Click on create role
         driver.findElement(By.xpath("//button[normalize-space()='Create Role']")).click();
         Thread.sleep(6000);
         
         Row DR = sheet.createRow(rowNum++);
         DR.createCell(0).setCellValue("Department role created");
         DR.createCell(1).setCellValue("Passed");
         DR.createCell(2).setCellValue("Department role created successfully");
         
         
         //scroll down to see the department role
         
         WebElement element = driver.findElement(By.xpath("//div[10]//div[1]//div[2]//button[3]"));
         ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
         
         Thread.sleep(2000);
         
         
         
         // Click on add parent role
         
         driver.findElement(By.xpath("//div[@class='flex items-center gap-2'][div[contains(text(),'manik')]]/parent::div/div[2]/button[3]")).click();
         Thread.sleep(2000);
                          
         // Provide the name of parent role
         
         driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Parent 1");
         Thread.sleep(2000);
         
         //Click on feedback write access
         
         driver.findElement(By.xpath("//div[@class='rounded-md border bg-white']//div[1]//div[2]//div[2]//button[1]")).click();
         Thread.sleep(1000);
         
         //Click on KM write access
         
         driver.findElement(By.xpath("//div[@class='divide-y']//div[2]//div[2]//div[2]//button[1]")).click();
         Thread.sleep(1000);
         
         // Click on create parent role button
         
         driver.findElement(By.xpath("//button[normalize-space()='Create Role']")).click();
         Thread.sleep(8000);
         
        
         
         
         // Click to expand the department role
         
         driver.findElement(By.xpath("//div[contains(normalize-space(.),'manik')]/preceding-sibling::*[1][name()='svg']")).click();
         Thread.sleep(3000);
                          
         
         // Click on add child role
         
         driver.findElement(By.xpath("//div[@class='flex items-center gap-2'][div[contains(text(),'Parent 1')]]/parent::div/div[2]/button[3]")).click();
         Thread.sleep(2000);
                          
         
         // provide the name of child role
         
         driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Child2");
         Thread.sleep(2000);
         
         // Click on create child role
         
         driver.findElement(By.xpath("//button[normalize-space()='Create Role']")).click();
         Thread.sleep(7000);
         
         //click on parent role to expand
         
         driver.findElement(By.xpath("//div[contains(normalize-space(.),'Parent 1')]/preceding-sibling::*[1][name()='svg']")).click();
         Thread.sleep(2000);
                                   
         
         //click on delete child role
         
         driver.findElement(By.xpath("//body//div//div[@data-onboarding='role-hierarchy-info']//div//div//div//div//div//div//button[2]")).click();
         Thread.sleep(2000);
         
         // confirm delete child role
         
         driver.findElement(By.xpath("//button[normalize-space()='Delete']")).click();
         Thread.sleep(7000);
         
         // Click on delete parent role
         
         driver.findElement(By.xpath("//div[contains(@class,'mt-2 ml-4 space-y-2')]//button[2]")).click();
         Thread.sleep(2000);
         
         //click to confirm delete button
         
         driver.findElement(By.xpath("//button[normalize-space()='Delete']")).click();
         Thread.sleep(6000);
         
                  
         //delete role
         driver.findElement(By.xpath("//main//div[8]//div[1]//div[2]//button[2]")).click();
         Thread.sleep(3000);
        
         //confirm delete button
         driver.findElement(By.xpath("//button[normalize-space()='Delete']")).click();
         Thread.sleep(5000);
         
         
         Row DelR = sheet.createRow(rowNum++);
         DelR.createCell(0).setCellValue("Department role deleted");
         DelR.createCell(1).setCellValue("Passed");
         DelR.createCell(2).setCellValue("Department role deleted successfully");  
         
         
        //Click on add new user in User management
         
         driver.findElement(By.xpath("//button[normalize-space()='Add New User']")).click();
         Thread.sleep(2000);
         
         // provide name in invite new user dialog box
         
         driver.findElement(By.xpath("/html/body/div[4]/form/div[1]/input")).sendKeys("ABC");
         Thread.sleep(2000);
         
         // provide email in invite new user dialog box
         
         driver.findElement(By.xpath("/html/body/div[4]/form/div[2]/input")).sendKeys("abc@company.com");
         Thread.sleep(2000);
         
         // Click on select roles for the new user
         
         driver.findElement(By.xpath("/html/body/div[4]/form/div[3]/button")).click();
         Thread.sleep(2000);
         
         //Select role for the new user
         
         driver.findElement(By.xpath("/html/body/div[5]/div/div[1]/div[5]")).click();
         Thread.sleep(2000);
         
         // Click on invite user
         driver.findElement(By.xpath("/html/body/div[4]/form/button")).click();
         Thread.sleep(2000);
         
         // Scroll the user list
         
         WebElement delete = driver.findElement(By.xpath("/html/body/div[1]/main/div/div[2]/div[1]/div[2]/div/div/div/div[1]/table/tbody/tr[1]/td[5]/button[2]"));
         JavascriptExecutor js = (JavascriptExecutor) driver;
         
         js.executeScript("arguments[0].scrollIntoView({block: 'nearest', inline: 'start'});", delete);
         
         Thread.sleep(2000);
         
         
         
         // Delete the new account
         
         driver.findElement(By.xpath("/html/body/div[1]/main/div/div[2]/div[1]/div[2]/div/div/div/div[1]/table/tbody/tr[1]/td[5]/button[2]")).click();
         Thread.sleep(2000);
         
         // Confirm to delete the account
         
         driver.findElement(By.xpath("/html/body/div[4]/div[2]/button[2]")).click();
         Thread.sleep(3000);                    
         
         
        //Click on account to go to knowledge and feedback
         
         driver.findElement(By.xpath("//div[@type='button']")).click();
         Thread.sleep(2000);
         
         // Click on Knowledge and feedback
         
         driver.findElement(By.xpath("//a[normalize-space()='Knowledge & Feedback']")).click();
         Thread.sleep(4000);
         
         
         //verify KM page
         try {
     	    // Example: Verify that "Knowledge Management" page is loaded
     	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

     	    // Wait for a unique element/text on the page
     	    WebElement pageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
     	        By.xpath("//*[contains(text(), 'Knowledge Management')]")
     	    ));

     	    if (pageElement.isDisplayed()) {
     	        // Write Passed in Excel
     	        Row verifyRow = sheet.createRow(rowNum++);
     	        verifyRow.createCell(0).setCellValue("Knowledge menegement");
     	        verifyRow.createCell(1).setCellValue("Passed");
     	        verifyRow.createCell(2).setCellValue("Knowledge Management page loaded successfully");
     	    } else {
     	        // Write Failed in Excel
     	        Row verifyRow = sheet.createRow(rowNum++);
     	        verifyRow.createCell(0).setCellValue("Knowledge management");
     	        verifyRow.createCell(1).setCellValue("Failed");
     	        verifyRow.createCell(2).setCellValue("Page element not visible");
     	    }
     	} catch (Exception e) {
     	    // Log error in Excel
     	    Row verifyRow = sheet.createRow(rowNum++);
     	    verifyRow.createCell(0).setCellValue("Page Population");
     	    verifyRow.createCell(1).setCellValue("Failed");
     	    verifyRow.createCell(2).setCellValue("Error: " + e.getMessage());
     	}
         
         //Upload document in Knowledge Management
         
         driver.findElement(By.xpath("//button[@class='inline-flex items-center justify-center whitespace-nowrap rounded-md text-sm font-medium transition-colors focus-visible:outline-none focus-visible:ring-1 focus-visible:ring-ring disabled:pointer-events-none disabled:opacity-50 shadow h-9 bg-blue-950 py-2 px-4 text-white hover:bg-blue-900']")).click();
         Thread.sleep(2000);
         
         //Define file path to attach pdf
         
         String filePaths = "C:\\Users\\manik.vasudev\\Downloads\\aaa\\completion_certificates_cf39093a-e76b-4056-a613-96a9a8115fcb_course_completion_certificate.pdf"; // Ensure this is a PDF file

         // Validate if the file is a PDF before uploading
         if (filePaths.endsWith(".pdf")) {
             // Locate file input element and upload file
             WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']"));
             fileInput.sendKeys(filePaths);
             System.out.println("PDF file uploaded successfully!");
         } else {
             System.out.println("Invalid file type. Please select a PDF file.");
         }
         
         Thread.sleep(2000);
         
         //Select role for uploading document
         
         driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[3]/button")).click();
         Thread.sleep(5000);
         
         driver.findElement(By.xpath("(//div[@role='option'])[6]")).click();
         Thread.sleep(3000);
         
         
         //Click on upload button
         
         driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[4]/button")).click();
         Thread.sleep(10000);
         
         // Click on approve button for document
         
         driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div[2]/div/div[2]/div[1]/div/div[2]/div[2]/div/div/div/table/tbody/tr[1]/td[6]/div/div/button[2]")).click();
         Thread.sleep(50000);         
         
         // Delete the document
         
         driver.findElement(By.xpath("//button[@title='Delete document']")).click();
         Thread.sleep(1000);            
         
         // Click on continue button to delete the document
         driver.findElement(By.xpath("//button[normalize-space()='Continue']")).click();
         Thread.sleep(15000);       
         
       
        
         
         
         
        //click on feedback
         driver.findElement(By.xpath("(//button[normalize-space()='Feedback'])[1]")).click();
         Thread.sleep(2000);
         
         
         Row feedback = sheet.createRow(rowNum++);
         feedback.createCell(0).setCellValue("feedback page populated");
         feedback.createCell(1).setCellValue("Passed");
         feedback.createCell(2).setCellValue("feedback page populated successfully");    
        
         
         
         //click on connectors
         driver.findElement(By.xpath("/html/body/div[1]/aside/div[2]/div/button[1]")).click();
         Thread.sleep(2000);
         
         
         //click on account (2)
         driver.findElement(By.xpath("//div[@type='button']")).click();
         Thread.sleep(2000);
        
         
         // click on admin panel
         driver.findElement(By.xpath("//a[normalize-space()='Admin Panel']")).click();
         Thread.sleep(3000);
         
         
         //click on account (3)
         driver.findElement(By.xpath("//div[@type='button']")).click();
         Thread.sleep(2000);
         
        
         // Click on update profile
         driver.findElement(By.xpath("//div[@class='flex items-center gap-3 px-4 py-2.5 text-sm text-gray-700 hover:bg-gray-50 cursor-pointer transition-colors']")).click();
         Thread.sleep(5000);
         
         //click on account (2)
         driver.findElement(By.xpath("//div[@type='button']")).click();
         Thread.sleep(2000);
        
        
         //click on logout
         driver.findElement(By.xpath("//div[@class='flex items-center gap-3 px-4 py-2.5 text-sm text-red-600 hover:bg-red-50 cursor-pointer transition-colors']")).click();
         Thread.sleep(6000);    

    
         
         
         


      /*   WebElement userManagement = driver.findElement(By.xpath("//a[@title='User Management']//*[name()='svg']"));
        if (userManagement.isDisplayed()) {
            userManagement.click();
            Thread.sleep(2000);

            WebElement userPage = driver.findElement(By.xpath("/html/body/div[1]/main/div/h1"));
            String UM = userPage.getText();

            Row userManagementRow = sheet.createRow(rowNum++);
            userManagementRow.createCell(0).setCellValue("User Management");

            if (UM.contains("User Management")) {
                userManagementRow.createCell(1).setCellValue("Passed");
                userManagementRow.createCell(2).setCellValue("User management page is populating successfully");
            } else {
                userManagementRow.createCell(1).setCellValue("Failed");
                userManagementRow.createCell(2).setCellValue("User management page is not populating successfully");
            }
        } else {
            Row userManagementRow = sheet.createRow(rowNum++);
            userManagementRow.createCell(0).setCellValue("User Management");
            userManagementRow.createCell(1).setCellValue("Failed");
            userManagementRow.createCell(2).setCellValue("User Management button not found");
        }

        /*driver.findElement(By.xpath("//button[normalize-space()='Add Department']")).click();
        Thread.sleep(2000);
        Row AddDep = sheet.createRow(rowNum++);
        AddDep.createCell(0).setCellValue("Add department");
        AddDep.createCell(1).setCellValue("passed");
        AddDep.createCell(2).setCellValue("department box open");

        driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("department1");
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[4]/div[2]/button")).click();
        Thread.sleep(2000);
        Row DepCreted = sheet.createRow(rowNum++);
        DepCreted.createCell(0).setCellValue("Create new department");
        DepCreted.createCell(1).setCellValue("passed");
        DepCreted.createCell(2).setCellValue("New department is created");*/

       /* WebElement knowledgeManagement = driver.findElement(By.xpath("//a[@title='Knowledge Management']//*[name()='svg']"));
        if (knowledgeManagement.isDisplayed()) {
            knowledgeManagement.click();
            Thread.sleep(2000);

            WebElement knowledgePage = driver.findElement(By.xpath("/html/body/div[1]/main/div/div[1]/div[1]/h1"));
            String KM = knowledgePage.getText();

            Row knowledgeRow = sheet.createRow(rowNum++);
            knowledgeRow.createCell(0).setCellValue("Knowledge Management");

            if (KM.contains("Knowledge Management")) {
                knowledgeRow.createCell(1).setCellValue("Passed");
                knowledgeRow.createCell(2).setCellValue("Knowledge management page is populating successfully");
            } else {
                knowledgeRow.createCell(1).setCellValue("Failed");
                knowledgeRow.createCell(2).setCellValue("Knowledge management page is not populating");
            }
        } else {
            Row knowledgeRow = sheet.createRow(rowNum++);
            knowledgeRow.createCell(0).setCellValue("Knowledge Management");
            knowledgeRow.createCell(1).setCellValue("Failed");
            knowledgeRow.createCell(2).setCellValue("Knowledge Management button not found");
        }

        /*driver.findElement(By.xpath("//button[normalize-space()='Upload Documents']")).click();
        Thread.sleep(3000);

        String uploadFilePath = "C:\\Users\\manik.vasudev\\Downloads\\aaa\\completion_certificates_cf39093a-e76b-4056-a613-96a9a8115fcb_course_completion_certificate.pdf";
        if (uploadFilePath.endsWith(".pdf")) {
            WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']"));
            fileInput.sendKeys(uploadFilePath);
            System.out.println("PDF file uploaded successfully!");
        } else {
            System.out.println("Invalid file type. Please select a PDF file.");
        }

        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[3]/button")).click();
        Thread.sleep(2000);*/

       /* WebElement feedback = driver.findElement(By.xpath("//div[@class='relative w-6 h-6 right-1 w-6 h-6']//*[name()='svg']"));
        if (feedback.isDisplayed()) {
            feedback.click();
            Thread.sleep(2000);

            WebElement feedbackPage = driver.findElement(By.xpath("/html/body/div[1]/main/div/div[1]/h1"));
            String FB = feedbackPage.getText();

            Row feedbackRow = sheet.createRow(rowNum++);
            feedbackRow.createCell(0).setCellValue("Feedback Management");

            if (FB.contains("Feedback Management")) {
                feedbackRow.createCell(1).setCellValue("Passed");
                feedbackRow.createCell(2).setCellValue("Feedback management page is populating successfully");
            } else {
                feedbackRow.createCell(1).setCellValue("Failed");
                feedbackRow.createCell(2).setCellValue("feedback management page is not populating");
            }
        } else {
            Row feedbackRow = sheet.createRow(rowNum++);
            feedbackRow.createCell(0).setCellValue("Knowledge Management");
            feedbackRow.createCell(1).setCellValue("Failed");
            feedbackRow.createCell(2).setCellValue("Knowledge Management button not found");
        }*/

        // Write results to Excel file
        try (FileOutputStream fileOut = new FileOutputStream(file)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Clean up
        workbook.close();
        driver.quit();
    }
}
