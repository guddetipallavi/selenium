package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskHandlingPopup {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(3000);
		
		//close the popup
		driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//label[@for=\"fromCity\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//p[text()='Hyderabad, India']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//label[@for=\"toCity\"]")).click();
		driver.findElement(By.xpath("//p[text()='Mumbai, India']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		driver.findElement(By.xpath("//div[@aria-label=\"Fri Sep 19 2025\"]")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
	
		
	}

}
