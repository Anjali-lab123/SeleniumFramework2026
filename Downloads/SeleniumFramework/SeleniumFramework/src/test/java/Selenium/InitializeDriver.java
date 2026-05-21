package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InitializeDriver {
	
	public void initializeDriver() {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/");
	
}
}
