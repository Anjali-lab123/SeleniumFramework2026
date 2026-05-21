package Selenium;
import org.testng.ITestResult;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testcontainers.shaded.org.apache.commons.io.FileUtils;
import org.openqa.selenium.TakesScreenshot;


public class EcommerceApplicationPageOrientation extends BaseTest {
	

	@Test(dataProvider = "getData" ,groups={"Righttest"})
	public void Execution(HashMap<String ,String> input) throws InterruptedException, IOException {

		
		landingpage.login( input.get("Username") , input.get("Password"));


		ProductCatalogue productcatalogue = new ProductCatalogue(driver);
		productcatalogue.listOfProducts();
//		wait.visibilityOfElement(By.cssSelector(".ng-tns-c4-6.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-success"));
//		wait.invisibilityOfElement((By.cssSelector(".ng-tns-c4-6.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-success"))); 
        WaitMechanism wait = new WaitMechanism();
		
		wait.invisibilityOfWebElements(driver.findElement(By.cssSelector("[class*='flyInOut']")));	
		////div[@aria-label='Product Added To Cart']
		CheckOut addtocart = new CheckOut(driver);
		
		
		addtocart.checkout();
		addtocart.confirmorder();
		addtocart.getMessage();
	
//		Actions act = new Actions(driver);
//		act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
		
	}
	
	@DataProvider()
	public Object[][] getData() throws IOException {
		
		List<HashMap<String,String>> data = getJasonDataToString(System.getProperty("user.dir")+"//src//test//java//Selenium//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
		
		
//		
//		HashMap<Object, Object> map = new HashMap<Object,Object>();
//		map.put("Username","anjalimodi@gmail.com");
//		map.put("Password","Anu_gk@22422");
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("Username","anjalimodi@gmail.com");
//		map1.put("Password","Anu_gk@22422");
//		
//		return new Object[][] {{map},{map1}};
		
		//return new Object[][] {{"anjalimodi@gmail.com","Anu_gk@22422"},{"anjalimodi@gmail.com","Anu_gk22422"}};
	}


	

}
