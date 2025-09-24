package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplictWaitStatements {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		
		//Identify login btn and click
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(2000);
		//close the browser
		driver.quit();
		
		
	}

}
