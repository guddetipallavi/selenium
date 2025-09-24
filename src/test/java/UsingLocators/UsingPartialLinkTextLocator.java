package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPartialLinkTextLocator {
	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//navigate the application
		driver.get("https://demowebshop.tricentis.com/login");
		
		//Identify the username and pass the text
				driver.findElement(By.partialLinkText("Log")).click();
				Thread.sleep(3000);
				//Close the browser
				driver.quit();
		
		

	}

}


