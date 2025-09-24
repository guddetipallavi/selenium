package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitWaitStatements {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		
		//Identify login btn and click on it
		WebElement login = driver.findElement(By.id("loginBtn"));
		
		//Explicit wait using visibility of element
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.visibilityOf(login));
		
		login.click();
		
		//Explicit wait using title
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		
		System.out.println("Got the title");
		
		//Explicit wait using 
		//Identify email TF
		driver.findElement(By.id("Email")).sendKeys("Selenium123@gmail.com");
		
		//Identify pswd TF
		driver.findElement(By.id("Password")).sendKeys("abc123");
		
		//Identify Login 2 buttons
		WebElement login2 = driver.findElement(By.xpath("//span[text()='Login']"));
		
		//Explicit wait element to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(login2));
		
		login2.click();
		
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		
		
	}

}
