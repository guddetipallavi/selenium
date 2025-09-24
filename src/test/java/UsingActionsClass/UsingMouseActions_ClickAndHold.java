package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseActions_ClickAndHold {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		
		//Identify the circle and click and hold 
		WebElement circle = driver.findElement(By.id("circle"));
		Actions act = new Actions(driver);
		act.clickAndHold(circle).perform();
		Thread.sleep(3000);
		
		act.release(circle).perform();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
