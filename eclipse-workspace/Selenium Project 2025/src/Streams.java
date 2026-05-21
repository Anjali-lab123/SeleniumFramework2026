import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Streams {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		Pagination(driver);
		String[] names = { "Anu", "pinu", "Meenu", "Sonu", "tikku" };
		ArrayList<String> name = new ArrayList<String>();
		name.add("Anu");
		name.add("aiya");
		name.add("ttiya");
		name.add("Ananya");
		name.add("Shriya");
		name.add("tanya");

		int count = 0;
		for (int i = 0; i < name.size(); i++) {

			String newname = name.get(i);
			if (newname.startsWith("t")) {
				count++;

				// System.out.println(newname.endsWith("A"));
				// System.out.println(newname.toUpperCase());
			}

		}
		
		//System.out.println(count);
	//	name.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
//		List<String> name1= Arrays.asList("aman","priya","tarun","Akash","Azkashay","Anu","GK");
//		Stream<String> name2= Stream.of("aman","priya","tarun","Akash","Azkashay","Anu","GK").filter(s->s.startsWith("A")).limit(2).map(s->s.toUpperCase());
//				//name2.sorted().forEach(s->System.out.println(s));
//				Stream<String> newstream = Stream.concat(name.stream(), name1.stream());
//			boolean m= 	newstream.anyMatch(s->s.equalsIgnoreCase("Anu"));
//			//System.out.println(m);
//			Assert.assertTrue(m);
//			
//			List<String>  nm= name1.stream().collect(Collectors.toList());
//			System.out.println(nm.get(2));
//			
//			List<Integer> number = Arrays.asList(1,2,6,7,6,1,4);
//			number.stream().distinct().sorted().forEach(s->System.out.println(s));
		//	number.stream().sorted();
	}
	
	public static void Pagination(WebDriver driver) throws InterruptedException {
		
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)");
		
		List<WebElement> dropdown = driver.findElements(By.xpath("//tr/td[1]"));
//		List<String>dr1 = dropdown.stream().map(s->s.getText()).collect(Collectors.toList());
//		String dr2= dr1.get(2);
//		System.out.println(dr2);
		List<String> classlevel;
		do {
		classlevel = dropdown.stream().filter(s->s.getText().contains("Emma Brown")).map(s->getclassLevel(s)).collect(Collectors.toList());
//		Select value= new Select(dropdown);
//		value.selectByValue("-1");
//		driver.findElement(By.xpath("//tr/th[1]")).click();

		classlevel.forEach(s->System.out.println(s));
		if(classlevel.size()<1)
		{
			driver.findElement(By.xpath("//a[text()='Next']")).click();
			Thread.sleep(2000);
		}
		}while(classlevel.size()<1);
	
		
	}

	private static String getclassLevel(WebElement dropdown) {
		// TODO Auto-generated method stub
		
		String newval = dropdown.findElement(By.cssSelector("tbody tr:nth-child(1) td:nth-child(3)")).getText();
		return newval;
		
	}
	
	private static void scrollBy(WebElement driver) {
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.ScrollBy(0.700)");
		
	}

}
