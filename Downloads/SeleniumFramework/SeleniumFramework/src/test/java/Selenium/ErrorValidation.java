package Selenium;

import org.testng.AssertJUnit;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.GregorianCalendar;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testcontainers.shaded.org.apache.commons.io.FileUtils;
import org.openqa.selenium.TakesScreenshot;

public class ErrorValidation extends BaseTest {

	@Test(retryAnalyzer = Retry.class)
	public void Execution() throws InterruptedException, IOException {

		driver.findElement(By.id("userEmail")).sendKeys("anjalimodi@gmail.com");
         driver.findElement(By.id("userPassword")).sendKeys("Anu_gk@2242");
		

		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//	WebElement loginsuccess = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("[class*='flyInOut']"))));

		List<WebElement> products = driver.findElements(By.cssSelector(".card-body"));
		WebElement cartproduct = products.stream()
				.filter(product -> product.findElement(By.xpath("//div/h5/b")).getText().equals("ZARA COAT 3"))
				.findFirst().orElse(null);

		cartproduct.findElement(By.xpath("//button[text()=' Add To Cart']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
		System.out.println(driver.findElement(By.id("toast-container")).getText());
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".toast-container")));
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		List<WebElement> cartprod = driver.findElements(By.cssSelector(".cartSection h3"));
		Assert.assertTrue(cartprod.stream().anyMatch(pro -> pro.getText().equals("ZARA COAT 3")));
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");

		List<WebElement> country = driver.findElements(By.cssSelector(".ta-item"));
		for (WebElement option : country) {
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();

				break;
			}

		}

//	Actions act = new Actions(driver);
//	act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
		driver.findElement(By.xpath("(//div/a)[2]")).click();
		String message = driver.findElement(By.xpath("//tr/td/h1")).getText();
		Assert.assertEquals("Thankyo for the order.",message);
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		System.out.println(message);

	}

}
