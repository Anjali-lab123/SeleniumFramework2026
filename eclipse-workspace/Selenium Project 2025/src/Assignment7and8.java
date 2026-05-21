import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7and8 {

	public static void main(String[] args) throws InterruptedException {

		// TODO Auto-generated method stub
		// Assignment 7
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		System.out.println("Number of Row: " + driver.findElements(By.cssSelector("table[class='table-display'] tr")).size());
		System.out.println("Number of column: " + driver.findElements(By.cssSelector("table[class='table-display'] th")).size());
		System.out.println("Value of second column: " + driver.findElement(By.cssSelector(".table-display tr:nth-child(3)")).getText());

		// Assignment 8

		driver.findElement(By.id("autocomplete")).sendKeys("Den");
		Thread.sleep(5000);
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("Denmark")) {
				option.click();

				break;
			}
		}

	}

}
