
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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class timestamp {

    public static void main(String[] args) throws IOException, InterruptedException {

        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://docq.scalong.com/");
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

        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("manikv@ibosstech-us.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Test@1234");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(5000);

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

        WebElement chatIcon = driver.findElement(By.xpath("//a[@title='Chat']//*[name()='svg']"));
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
        }

        WebElement userManagement = driver.findElement(By.xpath("//a[@title='User Management']//*[name()='svg']"));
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

        WebElement knowledgeManagement = driver.findElement(By.xpath("//a[@title='Knowledge Management']//*[name()='svg']"));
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

        WebElement feedback = driver.findElement(By.xpath("//div[@class='relative w-6 h-6 right-1 w-6 h-6']//*[name()='svg']"));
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
        }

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
