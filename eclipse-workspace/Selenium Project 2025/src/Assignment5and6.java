import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment5and6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		// Assignment 5

		driver.get("http://the-internet.herokuapp.com/nested_frames");

		WebElement frameset = driver.findElement(By.tagName("frameset"));
		// driver.switchTo().frame(frameset);
		System.out.println(driver.findElements(By.tagName("frameset")).size());
		System.out.println(frameset.findElements(By.tagName("frame")).size());
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-middle");
		System.out.println(driver.findElement(By.id("content")).getText());
		driver.switchTo().defaultContent();

		// Assignment 6
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");

		String option2 = driver.findElement(By.cssSelector("label[for='benz']")).getText();

		driver.findElement(By.id("checkBoxOption2")).click();
		driver.findElement(By.id("dropdown-class-example")).click();
	WebElement options = driver.findElement(By.id("dropdown-class-example"));
		
		Select correctval = new Select(options);
	correctval.selectByVisibleText(option2);
	driver.findElement(By.id("name")).sendKeys(option2);
	driver.findElement(By.id("alertbtn")).click();
	System.out.println(driver.switchTo().alert().getText());
	String concate = driver.switchTo().alert().getText().split(",")[0];
	String nconcate= concate.split(" ")[1].trim();
	System.out.println(concate + nconcate);
	driver.switchTo().alert().accept();
	if(nconcate.equals(option2)) {
		System.out.println("Element match");
	}
		else {
			System.out.println("Element not match");
		}
		
	
	

		
		}

	}


