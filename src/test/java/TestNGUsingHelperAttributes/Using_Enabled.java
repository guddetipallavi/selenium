package TestNGUsingHelperAttributes;

import org.testng.annotations.Test;

public class Using_Enabled {
	
@Test
	
	public void login() {
		System.out.println("login");
		
	}
	
	@Test
	public void register() {
		System.out.println("reg");
		
	}

	@Test(enabled = false)
	public void create() {
		System.out.println("create");
	}

}
