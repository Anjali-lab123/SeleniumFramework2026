import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {

	public static void main(String[] args) throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select value = new Select(dropdown);
		
		value.selectByIndex(3);
		System.out.println(value.getFirstSelectedOption().getText());
		value.selectByValue("INR");
		Thread.sleep(1000);
		System.out.println(value.getFirstSelectedOption().getText());
		value.selectByVisibleText("AED");
		
		
	}
}
