package Selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testcontainers.shaded.org.apache.commons.io.FileUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	WebDriver driver;
    LandingPage landingpage;
@Test
	public void initializeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fls = new FileInputStream(
				System.getProperty("user.dir") + "//src//test//java//Selenium//GlobalData.properties");
		prop.load(fls);
		String browser = System.getProperty("browser") != null ? System.getProperty("browser") :prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();

		} else if (browser.equalsIgnoreCase("firefox")) {

			// firefox
			WebDriverManager.firefoxdriver().setup();
			WebDriver firefox = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {

			// edgeDriver
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@Test
	public List<HashMap<String, String>> getJasonDataToString(String dir) throws IOException {
		
		String jsonContent = FileUtils.readFileToString(new File (dir),StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){}
		);
		return data;
                        
	}
	
	public String  getScreenshot(String testCaseName ,WebDriver driver) throws IOException {
		
	TakesScreenshot ss= (TakesScreenshot)driver;
	File source = ss.getScreenshotAs(OutputType.FILE);
	File src = new File(System.getProperty("user.dir") + "//reports//" + testCaseName +".png");
    FileUtils.copyFile(source, src);
    return System.getProperty("user.dir") + "//reports//" + testCaseName +".png";
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage Navigation() throws IOException {

		initializeDriver();
		landingpage = new LandingPage(driver);
		landingpage.navigate();
		return landingpage;
	}
	@AfterMethod
	public void closeDriver()
	{
		driver.close();
	}

}
