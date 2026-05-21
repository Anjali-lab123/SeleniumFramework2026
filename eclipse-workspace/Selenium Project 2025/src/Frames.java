import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		//code2
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement size = driver.findElement(By.id("gf-BIG"));
		System.out.println(size.findElements(By.tagName("a")).size());
		WebElement tab = size.findElement(By.xpath("//div/table/tbody/tr/td[1]/ul"));
		System.out.println(tab.findElements(By.tagName("a")).size());
	
		for(int i=1;i<tab.findElements(By.tagName("a")).size();i++) {
			
			
		    String clicklink = Keys.chord(Keys.CONTROL,Keys.ENTER);
			tab.findElements(By.tagName("a")).get(i).sendKeys(clicklink);
			Thread.sleep(5000);
		}
		
		Set<String> window = driver.getWindowHandles();
		Iterator<String> it = window.iterator();
		while(it.hasNext()) {
			
			//driver.switchTo().window(it.next());
			System.out.println(driver.switchTo().window(it.next()).getTitle());
		}
		
		

		
		
		
		
		
		
		
		
		
		//code1
//		driver.get("https://jqueryui.com/droppable/");
//		System.out.println(driver.findElements(By.tagName("iframe")).size());
//		driver.switchTo().frame(0);
//		
//		Actions act = new Actions(driver);
//	//	WebElement frame = driver.findElement(By.cssSelector("iframe.demo-frame"));
//		
//		WebElement one = driver.findElement(By.id("draggable"));
//		WebElement two = driver.findElement(By.id("droppable"));
//		System.out.println(driver.findElement(By.id("droppable")).getText());
//		act.dragAndDrop(one,two).build().perform();
//		System.out.println(driver.findElement(By.id("droppable")).getText());
//		driver.switchTo().defaultContent();
	}
	
	

}
