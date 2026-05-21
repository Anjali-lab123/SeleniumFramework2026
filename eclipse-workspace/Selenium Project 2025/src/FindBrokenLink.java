import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindBrokenLink {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(2000);
		//Take screenshot
//	   File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//	   FileUtils.copyFile(src,new File("C:\\Users\\Asus\\anjali\\scrn.png"));
	    
		
		//Broken Links
		WebElement url = driver.findElement(By.cssSelector("a[href*='brokenlink']"));
		 String linkUrl = url.getDomAttribute("href");
		 URL linkUr = new URL(linkUrl);
		 HttpURLConnection httpURLConnect = (HttpURLConnection) linkUr.openConnection();
	
		 httpURLConnect.setConnectTimeout(5000);
         httpURLConnect.connect();
         if(httpURLConnect.getResponseCode()>=400)
         {
         	System.out.println("HTTP STATUS - " + httpURLConnect.getResponseMessage() + "is a broken link");
         }    
    
         //Fetching and Printing the response code obtained
         else{
             System.out.println("HTTP STATUS - " + httpURLConnect.getResponseMessage());
         }
		HttpURLConnection htp =  (HttpURLConnection)(url).openConnection();
		HttpURLConnection link  =(HttpURLConnection)url.openConnection();
		
	}
	
	
	
	
	

}
