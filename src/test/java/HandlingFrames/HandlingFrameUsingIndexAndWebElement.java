package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameUsingIndexAndWebElement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(3000);
		
		//Switch the driver control to the frame
		//Using webElement
		WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
		driver.switchTo().frame(frame);
		
		//Using index
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		
		//Identify the Username TF
		driver.findElement(By.id("username")).sendKeys("selenium");
		Thread.sleep(3000);
		
		//Identify the pswd TF
		driver.findElement(By.id("password")).sendKeys("abc@123");
		Thread.sleep(3000);
		
		//Click on login btn
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
		
		//Switch back to the driver control to the main webpage
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		

	}

}
