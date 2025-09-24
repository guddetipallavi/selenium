package Html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {
	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigating to an application
		driver.get("file:///C:/Users/pallavi/OneDrive/Desktop/SampleLoginWebpage.html");
		
		//Identify username Textfield and pass the text
		driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
		Thread.sleep(10000);
		
		//Identify password Textfield and pass the text
		driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
		Thread.sleep(10000);
		
		//identify forgotten password link and click on it
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(10000);
		
		//close the browser
		driver.quit();

	}

}
