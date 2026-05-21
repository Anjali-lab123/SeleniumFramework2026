package Selenium;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EcommerceApplication {

	@Test
	public void summary()
	{
		// TODO Auto-generated method stub
		// WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("anjalimodi@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Anu_gk@22422");
		driver.findElement(By.id("login")).click();
		List<WebElement> products = driver.findElements(By.cssSelector(".card-body"));
		WebElement cartproduct = products.stream()
				.filter(product -> product.findElement(By.xpath("//div/h5/b")).getText().equals("ZARA COAT 3"))
				.findFirst().orElse(null);

		cartproduct.findElement(By.xpath("//button[text()=' Add To Cart']")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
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

//		Actions act = new Actions(driver);
//		act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
		driver.findElement(By.xpath("(//div/a)[2]")).click();
		String message = driver.findElement(By.xpath("//tr/td/h1")).getText();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		System.out.println(message);

	}

}
