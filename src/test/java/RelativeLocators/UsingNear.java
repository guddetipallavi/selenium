package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingNear {
	public 
	static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Identify the cart link
		WebElement cart = driver.findElement(By.linkText("Cart"));
		
		//Using cart Identify "login" btn and click on it
				driver.findElement(RelativeLocator.with(By.tagName("a")).near(cart)).click();
				Thread.sleep(30000);
				
				//close the browser
				driver.quit();
				
	}

}
