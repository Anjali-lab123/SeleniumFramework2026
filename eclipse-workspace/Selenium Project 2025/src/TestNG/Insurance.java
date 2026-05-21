package TestNG;

import org.testng.annotations.Test;

public class Insurance {

	@Test(dependsOnMethods="groups")
	public void LICInc() {
		
		System.out.println("LIC Insurance");
	}
	
	@Test(enabled=false)
	public void SBIInc() {
		
		String SBIInc = "SBI Inc";
		System.out.println(SBIInc);
		
		
	}
	@Test
	 
	  public void groups() {
		
		  System.out.println("Calling group 2 ");
	  }
	  
	  
}
