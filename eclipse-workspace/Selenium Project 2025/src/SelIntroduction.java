import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Invoke chrome driver
    System.setProperty("webdriver.chrome.driver","/Users/Asus/Documents/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver(); 
		//WebDriver der = new ChromeDriver();
		
		
		//Invoke firefox(gecko) driver
	     // System.setProperty("webdriver.gecko.driver","/Users/Asus/Documents/chromedriver-win64/chromedriver-win64/gecko.exe");
			//WebDriver driver = new FirefoxDriver(); 
			
			//Invoke edge driver
		   //   System.setProperty("webdriver.edge.driver","/Users/Asus/Documents/chromedriver-win64/chromedriver-win64/msgedge.exe");
			//	WebDriver driver = new msgedgeDriver(); 
				
				
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));			
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("anu");
		driver.findElement(By.name("inputPassword")).sendKeys("modi");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("rahul");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("test@rrec.com");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).clear();
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("23456789");//parenttag/childtag
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click(); //parent.child ex tagname.classname
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		
		System.out.println(driver.getCurrentUrl()); 
		//System.out.println(driver.getPageSource());
		System.out.println(driver.getTitle()); 
	//	driver.close();
	}

}
