package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingThreadWaitStatements {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(30000);
		
		//Identify login btn and click
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(2000);
		
		//close the browser
		driver.quit();
		

		
	}

}
