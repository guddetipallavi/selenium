package Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//section[contains(text(),'Check Box')]")).click();
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//input[contains(@id,'domain_c')]")).click();
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//input[contains(@id,'mode_c')]")).click();
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//input[contains(@id,'mode_f')]")).click();
		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Thread.sleep(30000);
		
		driver.quit();

		
	}

}
