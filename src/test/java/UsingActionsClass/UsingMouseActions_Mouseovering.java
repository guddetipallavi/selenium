package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingMouseActions_Mouseovering {
		public static void main(String[] args) throws InterruptedException {
			
			//Launch the browser
			WebDriver driver = new ChromeDriver();
			
			//Maximize the window
			driver.manage().window().maximize();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			//Navigate to an application
			driver.get("https://www.amazon.in/");
			
			//Identify the prime element
			WebElement prime = driver.findElement(By.id("nav-link-amazonprime"));
			
			//Create an object for actions class
			Actions act = new Actions(driver);
			act.moveToElement(prime).perform();
			
			WebElement join = driver.findElement(By.id("pin-flyout-cta-button"));
			act.click(join).perform();
			Thread.sleep(3000);
			
			act.scrollByAmount(0, 700).perform();
			Thread.sleep(3000);
			
			//Identify the element
			WebElement gaming = driver.findElement(By.xpath("//h3[text()='Prime Gaming']"));
			act.scrollToElement(gaming).perform();
			Thread.sleep(3000);
			
			//close the browser
			driver.quit();
		}



}
