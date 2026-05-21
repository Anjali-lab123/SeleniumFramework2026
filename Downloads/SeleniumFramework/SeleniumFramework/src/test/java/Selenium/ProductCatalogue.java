package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductCatalogue extends EcommerceApplicationPageOrientation {

	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		// TODO Auto-generated constructor stub
    this.driver = driver;
       PageFactory.initElements(driver,this);
	}
	
	
	
	@FindBy(css = ".card-body")
	List<WebElement> products;

	By ProdutcBy = By.cssSelector(".card-body");
	
	@FindBy(xpath = "//button[text()=' Add To Cart']")
	WebElement click;

public void listOfProducts() throws InterruptedException {
		
		WebElement cartproduct = 	products.stream()
				.filter(product -> product.findElement(By.xpath("//div/h5/b")).getText().equals("ZARA COAT 3"))
				.findFirst().orElse(null);
		click.click();
	
//		WebDriverWait wait = new WebDriverWait(driver,DurationOf(10));
//		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@aria-label='Product Added To Cart']"))));
//		//System.out.println(driver.findElement(By.id("toast-container")).getText());
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//div[@aria-label='Product Added To Cart']"))));
	}


}
