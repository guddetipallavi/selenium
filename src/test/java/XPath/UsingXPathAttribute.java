package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathAttribute {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate the application
		driver.get("https://www.facebook.com/");

		//identify the un TF and pass the value
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("selenium");
		
		//identify the un TF and pass the value
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("abc123");
		
		//identify the login button and click on it
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
		
		//close the browser
		driver.quit();

}
}
