package HandlingPopups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopup {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		Thread.sleep(3000);
		
		//Fetching the parent window id
		String pwid = driver.getWindowHandle();
		
		//Clink on the product name link
		driver.findElement(By.xpath("//div[text()='IQOO Z10X 5G (Ultramarine, 128 GB)']")).click();
		Thread.sleep(3000);
		
		//Fetching all window id's
		Set<String> wids = driver.getWindowHandles();
		
		//Iterate all the window ids
		for(String s : wids)
		{
			
			//Switch the window
			driver.switchTo().window(s);
			
			if(driver.getTitle().contains("IQOO Z10X 5G ( 128 GB Storage, 6 GB RAM )")) {
				
				//click on add to cart button
				driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
				Thread.sleep(3000);
				
				//Switch to parent window
				driver.switchTo().window(pwid);
				Thread.sleep(3000);
				
				//fetch the parent window title
				System.out.println("Parent window title :" + driver.getTitle());
				
				//Close the browser
				driver.quit();
			}
		}
	}

}
