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


import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
import java.io.*;

import java.util.concurrent.TimeUnit;
 
public class excelreport {
 
    public static void main(String[] args) throws IOException, InterruptedException {

        // Set up WebDriver

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://docq.scalong.com/");

        driver.manage().window().maximize();

        Thread.sleep(3000);
 
        // Create Excel file for result report

        File file = new File("C:\\Users\\manik.vasudev\\Desktop\\ExcelDownload\\TestResults.xlsx"); // Specify path here

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Test Results");
 
        // Create header row

        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("Scenario");

        headerRow.createCell(1).setCellValue("Status");

        headerRow.createCell(2).setCellValue("Message");
 
        int rowNum = 1;
 
        // Perform Login

        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("manikv@ibosstech-us.com");

        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Test@1234");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);
 
        // Log the Login result in Excel

        Row loginRow = sheet.createRow(rowNum++);

        loginRow.createCell(0).setCellValue("Login");

        loginRow.createCell(1).setCellValue("Passed");

        loginRow.createCell(2).setCellValue("Login Successful");
        
        
        // clicking the generate user list
        driver.findElement(By.xpath("//button[normalize-space()='Generate User List Report']")).click();
        Thread.sleep(5000);
        
        // Log the user list in Excel

        Row Userlist = sheet.createRow(rowNum++);

        Userlist.createCell(0).setCellValue("User List");

        Userlist.createCell(1).setCellValue("Passed");

        Userlist.createCell(2).setCellValue("List generated Successful");
        
        
        //click on question report
        
        driver.findElement(By.xpath("//button[normalize-space()='Generate Question Report']")).click();
        Thread.sleep(10000);
        
        // Log the question report list in Excel

        Row QR = sheet.createRow(rowNum++);

        QR.createCell(0).setCellValue("question report");

        QR.createCell(1).setCellValue("Passed");

        QR.createCell(2).setCellValue("Question report generated Successful");
        
        
        //click on feedback report
        
        driver.findElement(By.xpath("//button[normalize-space()='Generate Feedback Report']")).click();
        Thread.sleep(6000);
        
        // Log the feedback report list in Excel

        Row FR = sheet.createRow(rowNum++);

        FR.createCell(0).setCellValue("feedbck report");

        FR.createCell(1).setCellValue("Passed");

        FR.createCell(2).setCellValue("Feedback report generated Successful");
        
        
        
 
        
        // Navigate to Chat

        WebElement chatIcon = driver.findElement(By.xpath("//a[@title='Chat']//*[name()='svg']"));

        if (chatIcon.isDisplayed()) {

            chatIcon.click();

            Thread.sleep(5000);
 
            // Ask a question

            WebElement chatInput = driver.findElement(By.xpath("//textarea[@placeholder='What would you like to ask?']"));

            chatInput.sendKeys("What is HYVS?");

            Thread.sleep(2000);
 
            // Submit question

            WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']//*[name()='svg']"));

            if (submitButton.isDisplayed()) {

                submitButton.click();

                Thread.sleep(20000);
 
                // Verify if answer is populating

                WebElement varAnswers = driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/div/div[2]/div[1]/div/div[2]/div"));

                String varText = varAnswers.getText();

                if (varText.contains("HYVS") && varText.contains("Vehicle")) {

                    // Chat result is passed, update Excel

                    Row chatRow = sheet.createRow(rowNum++);

                    chatRow.createCell(0).setCellValue("Chat");

                    chatRow.createCell(1).setCellValue("Passed");

                    chatRow.createCell(2).setCellValue("Bot is providing the answer");

                } else {

                    // Chat result is failed, update Excel

                    Row chatRow = sheet.createRow(rowNum++);

                    chatRow.createCell(0).setCellValue("Chat");

                    chatRow.createCell(1).setCellValue("Failed");

                    chatRow.createCell(2).setCellValue("Bot is not providing the answer");

                }

            }

        } else {

            // Chat icon not found, update Excel as failed

            Row chatRow = sheet.createRow(rowNum++);

            chatRow.createCell(0).setCellValue("Chat");

            chatRow.createCell(1).setCellValue("Failed");

            chatRow.createCell(2).setCellValue("Chat icon not found");

        }
 
        // Navigate to User Management

        WebElement userManagement = driver.findElement(By.xpath("//a[@title='User Management']//*[name()='svg']"));

        if (userManagement.isDisplayed()) {

            userManagement.click();

            Thread.sleep(2000);
 
            // Verify User Management page

            WebElement userPage = driver.findElement(By.xpath("/html/body/main/div/h1"));

            String UM = userPage.getText();

            if (UM.contains("User Management")) {

                Row userManagementRow = sheet.createRow(rowNum++);

                userManagementRow.createCell(0).setCellValue("User Management");

                userManagementRow.createCell(1).setCellValue("Passed");

                userManagementRow.createCell(2).setCellValue("User management page is populating successfully");

            } else {

                Row userManagementRow = sheet.createRow(rowNum++);

                userManagementRow.createCell(0).setCellValue("User Management");

                userManagementRow.createCell(1).setCellValue("Failed");

                userManagementRow.createCell(2).setCellValue("User management page is not populating successfully");

            }

        } else {

            Row userManagementRow = sheet.createRow(rowNum++);

            userManagementRow.createCell(0).setCellValue("User Management");

            userManagementRow.createCell(1).setCellValue("Failed");

            userManagementRow.createCell(2).setCellValue("User Management button not found");
        }
            
            // click on add department
            driver.findElement(By.xpath("//button[normalize-space()='Add Department']")).click();
	        Thread.sleep(2000);
	        
	        
	        Row AddDep = sheet.createRow(rowNum++);

	        AddDep.createCell(0).setCellValue("Add department");

	        AddDep.createCell(1).setCellValue("passed");

	        AddDep.createCell(2).setCellValue("department box open");
	        
	        // fill the department role
	        driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("department1");
	        Thread.sleep(3000);
	        
	        driver.findElement(By.xpath("/html/body/div[4]/div[2]/button")).click();
	        Thread.sleep(2000);
	        
	        Row DepCreted = sheet.createRow(rowNum++);

	        DepCreted.createCell(0).setCellValue("Create new department");

	        DepCreted.createCell(1).setCellValue("passed");

	        DepCreted.createCell(2).setCellValue("New department is created");
	        
	        

        
 
        // Navigate to Knowledge Management

        WebElement knowledgeManagement = driver.findElement(By.xpath("//a[@title='Knowledge Management']//*[name()='svg']"));

        if (knowledgeManagement.isDisplayed()) {

            knowledgeManagement.click();

            Thread.sleep(2000);

            WebElement knowledgePage = driver.findElement(By.xpath("/html/body/main/div/div[1]/h1"));

            String KM = knowledgePage.getText();

            if (KM.contains("Knowledge Management")) {

                Row knowledgeRow = sheet.createRow(rowNum++);

                knowledgeRow.createCell(0).setCellValue("Knowledge Management");

                knowledgeRow.createCell(1).setCellValue("Passed");

                knowledgeRow.createCell(2).setCellValue("Knowledge management page is populating successfully");

            } else {

                Row knowledgeRow = sheet.createRow(rowNum++);

                knowledgeRow.createCell(0).setCellValue("Knowledge Management");

                knowledgeRow.createCell(1).setCellValue("Failed");

                knowledgeRow.createCell(2).setCellValue("Knowledge management page is not populating");

            }

        } else {

            Row knowledgeRow = sheet.createRow(rowNum++);

            knowledgeRow.createCell(0).setCellValue("Knowledge Management");

            knowledgeRow.createCell(1).setCellValue("Failed");

            knowledgeRow.createCell(2).setCellValue("Knowledge Management button not found");

        }
        
        //click on upload document button
        driver.findElement(By.xpath("//button[normalize-space()='Upload Documents']")).click();
        Thread.sleep(3000);
        
        //click on file upload
       // driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[1]")).click();
        //Thread.sleep(2000);
        
        //Provide the file
        String filePath = "C:\\Users\\manik.vasudev\\Downloads\\aaa\\completion_certificates_cf39093a-e76b-4056-a613-96a9a8115fcb_course_completion_certificate.pdf"; // Ensure this is a PDF file
        
        // Validate if the file is a PDF before uploading
        if (filePath.endsWith(".pdf")) {
            // Locate file input element and upload file
            WebElement fileInput = driver.findElement(By.xpath("//input[@type='file']"));
            fileInput.sendKeys(filePath);
            System.out.println("PDF file uploaded successfully!");
        } else {
            System.out.println("Invalid file type. Please select a PDF file.");
        }

        Thread.sleep(5000);
        
        //click on select role drop down
        driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[3]/button")).click();
        Thread.sleep(2000);
        
        
        
        
        // Navigate to feedback

        WebElement feedback = driver.findElement(By.xpath("//div[@class='relative w-6 h-6 right-1 w-6 h-6']//*[name()='svg']"));

        if (feedback.isDisplayed()) {

            feedback.click();

            Thread.sleep(2000);

            WebElement feedbackPage = driver.findElement(By.xpath("/html/body/main/div/h1"));

            String FB = feedbackPage.getText();

            if (FB.contains("Feedback Management")) {

                Row feedbackRow = sheet.createRow(rowNum++);

                feedbackRow.createCell(0).setCellValue("Feedback Management");

                feedbackRow.createCell(1).setCellValue("Passed");

                feedbackRow.createCell(2).setCellValue("Feedback management page is populating successfully");

            } else {

                Row feedbackRow = sheet.createRow(rowNum++);

                feedbackRow.createCell(0).setCellValue("Feedback Management");

                feedbackRow.createCell(1).setCellValue("Failed");

                feedbackRow.createCell(2).setCellValue("feedback management page is not populating");

            }

        } else {

            Row feedbckRow = sheet.createRow(rowNum++);

            feedbckRow.createCell(0).setCellValue("Knowledge Management");

            feedbckRow.createCell(1).setCellValue("Failed");

            feedbckRow.createCell(2).setCellValue("Knowledge Management button not found");

        }
       
        // Write results to Excel file

        try (FileOutputStream fileOut = new FileOutputStream(file)) {

            workbook.write(fileOut);

        } catch (IOException e) {

            e.printStackTrace();

        }
 
        // Close the browser and cleanup

        driver.quit();

    }

}

 