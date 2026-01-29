package Day31;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args) throws IOException {
		
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links"+ link.size());
		
		int bl=0;
		
		for(WebElement li:link)
		{
			String tl=li.getAttribute("href");
			//System.out.println(tl);
			
			if (tl==null || tl.isEmpty())
			{
				System.out.println("href attribute value is empty.");
				continue;
			}
			
			URL nl=new URL(tl);                  // it will convert String into URL format
			
			// send request to the server- open,connect
			
			HttpURLConnection conn=(HttpURLConnection) nl.openConnection();
			
			conn.connect();
			
			if(conn.getResponseCode()>=400)
			{
				System.out.println(tl+"      "+   " Broken link");
				bl++;
			}
			else
			{
				System.out.println(tl+"      "+   " Not a Broken link");
			}
		
			
		}
		
		System.out.println("total no of broken links"+ bl);
		
		

	}

}
