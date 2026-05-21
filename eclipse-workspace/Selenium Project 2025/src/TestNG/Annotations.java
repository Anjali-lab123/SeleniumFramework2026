package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Annotations {
	
	
	@Parameters({"Username","Password"})
	@Test
    public void cred(String Username , String Password) {
    	
    	System.out.println(Username + Password);
    }
	
	@Test(dataProvider="dataprovider")
    public void dp(String Name , String Password) {
    	
    	System.out.println(Name + Password);
    }
	
	@BeforeSuite
	public void beforeSuite() {
		
		System.out.println("I will execute before all class");
	}
	

    @AfterSuite
    public void afterSuite() {
    	System.out.println("i will execute after all class");
    }
    
    @BeforeClass
    public void beforeClass() {
    	
    	System.out.println("I will execute before class");
    }
    
    @AfterClass
    public void afterClass() {
    	
    	System.out.println("I will execute after class");    	
    }
    @BeforeMethod
    public void beforeMethod() {
    	
    	System.out.println("I will execute before method"); 
    	
    }
    
    @AfterMethod
    public void afterMethod() {
    	
    	System.out.println("I will execute after method"); 
    }
    @BeforeTest
    
    public void beforeTest() {
    	
    	System.out.println("I will execute before test"); 
    }
    
    @Test(groups="Mygrp")
    public void gropus() {
    	
    	System.out.println("Calling group 1"); 
    }
    
    @DataProvider
    public Object[][] dataprovider() {
    	return new Object[][] {
            {"fn", "fp"},
            {"sn", "sp"}
        };
    }
}
