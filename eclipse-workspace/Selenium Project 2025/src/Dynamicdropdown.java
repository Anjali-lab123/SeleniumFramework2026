import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Dynamicdropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().window().maximize();
//		driver.findElement(By.id("autosuggest")).sendKeys("ind");
//		Thread.sleep(3000);
//		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
//
//		for (WebElement option : options) {
//			if (option.getText().equalsIgnoreCase("India")) {
//				option.click();
//
//				break;
//			}
//		}
		
	
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a[value='BLR']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@value='AIP'])[2]")).click();
		Thread.sleep(3000);
		
//		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='AIP']")).click();
		//Assert.assertTrue(driver.findElement(By.cssSelector(".ui-state-default.ui-state-active.ui-state-hover")).isSelected());
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		Thread.sleep(5000);
	
	Assert.assertFalse(driver.findElement(By.cssSelector(".ui-state-default.ui-state-active.ui-state-hover")).isSelected());
	
		driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("ctl00_mainContent_view_date2")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		for (int i = 1; i < 6; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();

		}
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select value = new Select(dropdown);
		
		value.selectByIndex(3);
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();

	}

}
