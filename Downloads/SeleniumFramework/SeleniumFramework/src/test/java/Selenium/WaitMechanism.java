package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitMechanism extends BaseTest{

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	public void invisibilityOfElement(By Element) {
		
	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(Element));
	}
	
	public void invisibilityOfWebElements(WebElement Element) {
		
		
		wait.until(ExpectedConditions.invisibilityOf(Element));
		}
	
	public void visibilityOfElement(By Element) {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated( Element));
	}

}
