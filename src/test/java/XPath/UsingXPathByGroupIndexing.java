package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByGroupIndexing {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify UN TF using group indexing
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		
		//Identify pswd TF using group indexing
		driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc123");
		
		//Identify login btn and click on it
		driver.findElement(By.xpath("//button")).click();
		Thread.sleep(3000);
		
		//close the Browser
		driver.quit();
	}

}
