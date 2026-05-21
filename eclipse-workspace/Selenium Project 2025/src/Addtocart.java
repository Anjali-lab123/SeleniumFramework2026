import java.lang.reflect.Array;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Addtocart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		String[] veggie = { "Cucumber", "Cauliflower", "Beans" };
		int j = 0;
		List<WebElement> iteams = driver.findElements(By.xpath("//h4[@class='product-name']"));

		for (int i = 0; i <= iteams.size(); i++) {
			String[] trimeditemas = iteams.get(i).getText().split("-");
			String actualp = trimeditemas[0].trim();
			List iteamsNeeded = Arrays.asList(veggie);

			if (iteamsNeeded.contains(actualp)) {
				j++;
				// driver.findElement(By.xpath("//div[@class='product-action']/button")).get(i).click();
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

				if (j == veggie.length) {
					break;
				}
			}
			
		}
		
		driver.findElement(By.cssSelector("a[class='cart-icon'] img")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();

		Wait<WebDriver> wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		// driver.close();

	}

}
