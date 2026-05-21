import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class WindowActivities {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","/Users/Asus/Documents/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.google.com/");
//		
//		driver.navigate.to("https://www.amazon.in/");
//		driver.navigate.back();
//		driver.navigate.forward();
//		
		
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.xpath("//div/input[@name='name']")).sendKeys("Anjali");
		driver.findElement(By.xpath("//div/input[@name='email']")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//div/input[@id='exampleInputPassword1']")).sendKeys("1234");
		driver.findElement(By.xpath("//div/input[@id='exampleCheck1']")).click();
		
		WebElement dropdown = driver.findElement(By.cssSelector("select[id='exampleFormControlSelect1']"));
				Select option = new Select(dropdown);
				option.selectByVisibleText("Female");
				System.out.println(driver.findElement(By.cssSelector("select[id='exampleFormControlSelect1']")).getText());
		driver.findElement(By.xpath("(//div/input[@type='radio'])[2]")).click();
		driver.findElement(By.xpath("//div/input[@name='bday']")).sendKeys("11-02-2025");
		driver.findElement(By.cssSelector(".btn-success")).click();
		System.out.println(driver.findElement(By.cssSelector("div[class='alert alert-success alert-dismissible']")).getText());
		
	}

}
