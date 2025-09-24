package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIDLocators {
	public static void main(String[] args) {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigating to an application
		driver.get("https://www.facebook.com/");
		
		//Identify username Textfield and pass the text
		driver.findElement(By.id("email")).sendKeys("selenium");
		
		//Identify password Textfield and pass the text
		driver.findElement(By.id("pass")).sendKeys("abc123");
		
		
		}

}
