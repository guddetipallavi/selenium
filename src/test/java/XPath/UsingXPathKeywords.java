package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathKeywords {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify  UN TF and pass the text
		driver.findElement(By.xpath("//input[@name='email' or @aria-label='Email address or phone number']")).sendKeys("selenium");
		
		//Identify pswd TF and pass the text
		driver.findElement(By.xpath("//input[@aria-label='Password'  and @name='pass']")).sendKeys("abc123");
		
		//Identify the login button and click on it
		driver.findElement(By.xpath("//button[text(),'Log in' and @name='login']")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
