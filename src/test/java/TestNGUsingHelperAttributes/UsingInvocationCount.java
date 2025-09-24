package TestNGUsingHelperAttributes;

import org.testng.annotations.Test;

public class UsingInvocationCount {
	


@Test
	
	public void login() {
		System.out.println("login");
		
	}
	
	@Test
	public void register() {
		System.out.println("reg");
		
	}

	@Test(invocationCount = 3)
	public void create() {
		System.out.println("create");
	}


}
