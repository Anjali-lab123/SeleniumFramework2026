package Selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.Test;


public class ExtentReportsDemo extends BaseTest {
	
	

	 @Test
          public static ExtentReports config() {

	        String path = System.getProperty("user.dir") + "\\reports\\indexh.html";

	        ExtentSparkReporter reporter = new ExtentSparkReporter(path);

	        reporter.config().setReportName("Automation Test Results");

	        reporter.config().setDocumentTitle("Test Results");
	        
	      //  reporter.config().getTimeStampFormat();
	       
	       

	        ExtentReports  extent = new ExtentReports();

	        extent.attachReporter(reporter);	      	   

	        extent.setSystemInfo("Tester", "Anjali Modi");
	        
	       
	        
	       return extent;
	       
		

	    }

	    @Test
	    public void initialDemo() throws InterruptedException {

	     

	      //  System.setProperty("webdriver.chrome.driver",  "C:\\\\Users\\\\HarshS\\\\Documents\\\\chromedriver_win32\\\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        driver.get("https://rahulshettyacademy.com");

	        driver.getTitle();
	        
	        landingpage.login("anjalimodi@gmail.com", "Anu_gk@22422");
			
	        driver.manage().window().setSize(new Dimension(900, 800));
	 		ProductCatalogue productcatalogue = new ProductCatalogue(driver);
	 		productcatalogue.listOfProducts();
//	 		wait.visibilityOfElement(By.cssSelector(".ng-tns-c4-6.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-success"));
//	 		wait.invisibilityOfElement((By.cssSelector(".ng-tns-c4-6.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-success"))); 
	         WaitMechanism wait = new WaitMechanism();
	 		
	 		wait.invisibilityOfWebElements(driver.findElement(By.cssSelector("[class*='flyInOut']")));	
	 		////div[@aria-label='Product Added To Cart']
	 		CheckOut addtocart = new CheckOut(driver);
	 		
	 		
	 		addtocart.checkout();
	 		addtocart.confirmorder();
	 		addtocart.getMessage();
	 	
//	 		Actions act = new Actions(driver);
//	 		act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
	 		
	 	}


	    }


