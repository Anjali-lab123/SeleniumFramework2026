
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Locators {
	
	public static void main(String[] args) throws InterruptedException {
		//Assignmnet 2
		System.out.println("hello");
		String name = "Anu";
		 System.setProperty("webdriver.chrome.driver","/Users/Asus/Documents/chromedriver-win64/chromedriver-win64/chromedriver.exe");
			WebDriver driver = new ChromeDriver(); 
			  String password = getPassword(driver);
//			driver.get("https://rahulshettyacademy.com/locatorspractice/#");
		     driver.findElement(By.className("go-to-login-btn")).click();
			driver.findElement(By.id("inputUsername")).sendKeys(name);
			driver.findElement(By.cssSelector("input[type='password'")).sendKeys(password);
			System.out.println("stop1");
			//driver.findElement(By.xpath("//div/input[1]")).click();
		
		//	driver.findElement(By.xpath("//button[(@class='signInBtn')")).click();
			driver.findElement(By.className("signInBtn")).click();
			System.out.println("stop2");
			Thread.sleep(1000);
			System.out.println(driver.findElement(By.tagName("p")).getText());
		
			Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
			Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(),"Hello "+name+",");
			driver.findElement(By.className("logout-btn")).click();
			driver.close();
	
			
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException {
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("rahul");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("test@rrec.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("23456789");//parenttag/childtag
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click(); //parent.child ex tagname.classname
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.tagName("P")).getText());
		String password = driver.findElement(By.cssSelector("form p")).getText();
		String[] passarray = password.split("'");
		String passarray2 = passarray[1].split("'")[0];
		System.out.println(passarray2);
		return passarray2;
	
	}
	}


