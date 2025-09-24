package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	
	@Test
	public void demoTest()
	{
	System.out.println("message");
	Reporter.log("Hello");
	Reporter.log("Hello", true);
	}
	

}
