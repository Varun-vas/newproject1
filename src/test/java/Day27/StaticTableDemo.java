package Day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableDemo {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		//int rows=driver.findElements(By.tagName("tr")).size();
		System.out.println("Number of Rows:"+rows);
		
		int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int cols=driver.findElements(By.tagName("th")).size();
		System.out.println("Number of Columns:"+cols);
		
		//String value=driver.findElement(By.xpath("//*[@id=\"HTML1\"]/div[1]/table/tbody/tr[5]/td[1]")).getText();
		//System.out.println("Name of the column is:"+ value);
		
		/*for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=cols;c++)
			{
				String value=driver.findElement(By.xpath("//*[@id=\"HTML1\"]/div[1]/table/tbody/tr["+r+"]/td["+c+"]")).getText();
				System.out.print(value);
			}
			System.out.println();
		}*/
			
			
			for(int r=2;r<=rows;r++)
			{
				String author=driver.findElement(By.xpath("//*[@id=\"HTML1\"]/div[1]/table/tbody/tr["+r+"]/td[2]")).getText();
				if(author.equals("Amit"))
				{
					String bookname=driver.findElement(By.xpath("//*[@id=\"HTML1\"]/div[1]/table/tbody/tr["+r+"]/td[1]")).getText();
					System.out.println(bookname);
				}
					 
			}
			
			int sum=0;
			for(int r=2;r<=rows;r++)
			{
				String price=driver.findElement(By.xpath("//*[@id=\"HTML1\"]/div[1]/table/tbody/tr["+r+"]/td[4]")).getText();
				sum=sum+Integer.parseInt(price);
			}
			System.out.println("Total price:"+sum);
			
			
		}
		

	}


