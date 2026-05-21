package Cucumber;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Selenium.BaseTest;
import Selenium.CheckOut;
import Selenium.LandingPage;
import Selenium.ProductCatalogue;
import Selenium.WaitMechanism;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EcommerceApplicationPageOrientation extends BaseTest {

	WebDriver driver;


	@Given("^Login in with username (.+) and password (.+)$")
	public void login_in_with_username_and_password(String username, String password) throws IOException {

		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys(username);
        driver.findElement(By.id("userPassword")).sendKeys(password);
        driver.findElement(By.id("login")).click();
	}
	

	@When("^product add to cart(.+)$")
	public void product_add_to_cart(String productt) throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		WebElement loginsuccess = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("[class*='flyInOut']"))));

			List<WebElement> products = driver.findElements(By.cssSelector(".card-body"));
			WebElement cartproduct = products.stream()
					.filter(product -> product.findElement(By.xpath("//div/h5/b")).getText().equals(productt))
					.findFirst().orElse(null);

			cartproduct.findElement(By.xpath("//button[text()=' Add To Cart']")).click();

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
			System.out.println(driver.findElement(By.id("toast-container")).getText());
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".toast-container")));
			driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
	}

	@And("^click on checkout(.+)$")
	public void click_oncheckout(String productt) throws InterruptedException {
		List<WebElement> cartprod = driver.findElements(By.cssSelector(".cartSection h3"));
		Assert.assertTrue(cartprod.stream().anyMatch(pro -> pro.getText().equals(productt)));
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");

		List<WebElement> country = driver.findElements(By.cssSelector(".ta-item"));
		for (WebElement option : country) {
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();

				break;
			}

		}
	}
		

	@Then("(string) verify the success message")
	public void verigy_message(String message) {
		driver.findElement(By.xpath("(//div/a)[2]")).click();
	String	 messages = driver.findElement(By.xpath("//tr/td/h1")).getText();
		Assert.assertEquals(message,messages);		
		System.out.println(message);

	}

}
