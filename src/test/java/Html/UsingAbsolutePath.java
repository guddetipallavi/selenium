package Html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {
	public static void main(String[] args) throws InterruptedException {
		
		//Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigating to an applicatation
		driver.get("file:///C:/Users/pallavi/OneDrive/Desktop/SampleLoginWebpage.html");
		
		//Identify username textfield
		WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("selenium");
		Thread.sleep(10000);
		
		//Identify password Textfield
		WebElement pswd = driver.findElement(By.xpath("./html/body/input[2]"));
		pswd.sendKeys("abc123");
		Thread.sleep(10000);
		
		//Identify forgotten password link
		driver.findElement(By.xpath("./html/body/a")).click();
		Thread.sleep(10000);
	
		
		
		//close the browser
		driver.quit();
		//System.out.println("test");
	}

}
