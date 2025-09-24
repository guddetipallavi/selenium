package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByText {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify un TF using xpath by attribute and pass the text
		driver.findElement(By.xpath("//input[@data-testid='royal-email']")).sendKeys("selenium");
		
		//Identify pswd TF using xpath by attribute and pass the text
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("abc123");
		
		//Identify login button using xpath by text and click on it
		driver.findElement(By.xpath("//button[.='Log in']")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
