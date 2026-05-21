
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class ImplicitExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		
		
		//2lines common for both code //Assignmnt4
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		//code2
		
		driver.findElement(By.cssSelector("a.blinkingText")).click();
	Set<String> windows =  driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String one = it.next();
		String two = it.next();
		driver.switchTo().window(two);
		String pass = driver.findElement(By.cssSelector("p.im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		
		System.out.println(pass);
		driver.switchTo().window(one);
		driver.findElement(By.id("username")).sendKeys(pass);
		
		
		//Code1 Assigmnemnt 3
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
//		driver.findElement(By.id("password")).sendKeys("learning");
//		driver.findElement(By.xpath("(//input[@type='radio'] )[1]")).click();
//		
//		Assert.assertFalse(driver.findElement(By.xpath("(//label[@class='customradio'])[1]")).isSelected());
//		driver.findElement(By.xpath("(//input[@type='radio'])[1]")).click();
//		WebElement dropdown = driver.findElement(By.cssSelector("select.form-control"));
//	     Select values = new Select(dropdown);
//	     values.selectByValue("teach");
//	     driver.findElement(By.id("terms")).click();
//	     driver.findElement(By.id("signInBtn")).click(); 
//	     String[] phones = {"iphone X","Samsung Note 8"};
//	     
//	     for(int i=0;i<=phones.length;i++) {
//	    	 
//	    	 List array =  Arrays.asList(phones);
//	    	 if(array.contains(phones)) {
//	    		 driver.findElements(By.cssSelector("button[class='btn btn-info']")).get(i).click();
//	    	 }
//	    	 
//	     }
//	     driver.findElement(By.cssSelector("a.nav-link.btn.btn-primary")).click();
//	     driver.findElement(By.cssSelector("button.btn.btn-success")).click();
//	     driver.findElement(By.id("country")).sendKeys("Indore");
////	     WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
////	     wait.until(ExpectedConditions.loading());
//	   //  Thread.sleep(5000);
//	     ////div[@class='checkbox checkbox-primary']/input
//	     driver.findElement(By.cssSelector("label[for='checkbox2']")).click();
//	     driver.findElement(By.cssSelector("input[type='submit']")).click();
//	  
//	     System.out.println(driver.findElement(By.cssSelector("div.alert-dismissible")).getText());
//	     

	}

}
