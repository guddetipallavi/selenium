package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLocator {
	public static void main(String[] args) throws InterruptedException {
		
		//Launching the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify username Textfield and pass the text
		driver.findElement(By.className("_55r1")).sendKeys("selenium");
		
		//Identify password Textfield and pass the text
		driver.findElement(By.className("_9npi")).sendKeys("abc123");
		
		//Identify the login button and click on it
		driver.findElement(By.className("_42ft")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
