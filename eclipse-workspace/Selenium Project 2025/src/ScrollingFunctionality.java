import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class ScrollingFunctionality {

	
	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	JavascriptExecutor js =  (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,600)");
	Thread.sleep(2000);
	js.executeScript("document.querySelector('.tableFixHead').scrollTop='500'");
	List<WebElement> sum = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
	
	
	int totalsum = 0;
	for(int i=0;i<sum.size();i++) {
		
		 totalsum = totalsum + Integer.parseInt(driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)")).get(i).getText());
		
	}
	System.out.println(totalsum);
	int totals  = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
	Assert.assertEquals(totals,totalsum);
	
	
}
}
