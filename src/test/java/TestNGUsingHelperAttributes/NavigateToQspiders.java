package TestNGUsingHelperAttributes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class NavigateToQspiders {
    private Object BROWSER;

	@Parameters("browser")
	@Test(groups = "reg")
	public void qspiders() throws InterruptedException
	{
		WebDriver driver = null;
		//Launch the browser 
		if(BROWSER.equals("chrome")) {
		 driver = new ChromeDriver();
		} else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://qspiders.com/");
		
		System.out.println("qspiders");
		Thread.sleep(3000);
		
		//close the browser
				driver.quit();
		

	}

}
