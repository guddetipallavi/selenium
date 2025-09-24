package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class UsingFluentWait {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//Fluent wait
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		
		//condition: click on the login 
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[text()='Log in']")))).click();
		Thread.sleep(3000);
		
		//Condition:Identify the email TF and pass the text
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("Email")))).sendKeys("Selenium123@gmail.com");
		Thread.sleep(3000);
		
		//Condition : Identify the password TF and pass the text
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("Password")))).sendKeys("abc123");
		Thread.sleep(3000);
		
		//Condition: Identify the Remember Me and click on it
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("RememberMe")))).click();
		Thread.sleep(3000);
		
		//Condition : Identify the login button and click on it
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//input[@class='button-1 login-button']")))).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		
	}

}
