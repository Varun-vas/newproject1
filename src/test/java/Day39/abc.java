package Day39;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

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

public class abc {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://extractq.scalong.com/");
        driver.manage().window().maximize();

        // Read username and password from Excel
        String excelPath = "C:\\Users\\manik.vasudev\\Desktop\\testing AI\\New Microsoft Excel Worksheet.xlsx";
        String[] credentials = readExcelData(excelPath, 0); // Reads from first row

        // Wait for elements
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Enter username
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='text_input_1']")));
        usernameField.clear();
        usernameField.sendKeys(credentials[0]);

        // Enter password
        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='text_input_2']")));
        passwordField.clear();
        passwordField.sendKeys(credentials[1]);

        // Click Login button
        driver.findElement(By.xpath("//p[normalize-space()='Login']")).click();
        Thread.sleep(5000); // Wait for login to complete

        // Click on "Browse files" button
       // WebElement browseButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Browse files']")));
        //browseButton.click();
        Thread.sleep(2000);

        // Define file path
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

        // Close the browser
        driver.quit();
    }

    // Method to read username and password from Excel
    public static String[] readExcelData(String filePath, int rowIndex) throws IOException {
        FileInputStream file = new FileInputStream(new File(filePath));
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheetAt(0);

        Row row = sheet.getRow(rowIndex + 1); // Read row (Skipping header)
        String username = row.getCell(0).getStringCellValue();
        String password = row.getCell(1).getStringCellValue();

        workbook.close();
        file.close();

        return new String[]{username, password};
    }
}
