package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {
	
	
	WebDriver driver;
	public LandingPage(WebDriver driver){
		
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="userEmail")
	WebElement Username;
	
	@FindBy(id="userPassword")
	WebElement Password;
	
	@FindBy(id="login")
	WebElement Login;
	
	public void login(String Username1 , String Password2) {
	
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript(Username);
//		JavascriptExecutor js1 = (JavascriptExecutor)driver;
//		js.executeScript(Password);
		
		
		Actions a1= new Actions(driver);
		a1.sendKeys(Username,Username1).build().perform();
		a1.sendKeys(Password,Password2).build().perform();

		
		Login.click();
		
	}

	public void navigate() {
		
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
}