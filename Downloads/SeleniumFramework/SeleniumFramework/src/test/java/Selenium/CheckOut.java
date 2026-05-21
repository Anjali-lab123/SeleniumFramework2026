package Selenium;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut extends BaseTest{

	WebDriver driver;
	
	public CheckOut(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement cart;
	
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartproduct;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement clickcheckout;

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement placeholder;

	@FindBy(css = ".ta-item")
	List<WebElement> country;
	
	@FindBy(xpath="(//div/a)[2]")
	WebElement getmessage;
	
	@FindBy(xpath="//tr/td/h1")
	WebElement gettxt;

	public void checkout() throws InterruptedException {

	
		cart.click();

		Assert.assertTrue(cartproduct.stream().anyMatch(pro -> pro.getText().equals("ZARA COAT 3")));
		clickcheckout.click();

	}

	public void confirmorder() {

		placeholder.sendKeys("India");
		for (WebElement option : country) {
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();

				break;
			}

		}

	}
	
	public String getMessage() {
		
		getmessage.click();
	String message = gettxt.getText();
	Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
	System.out.println(message);
	return message;
	}

}