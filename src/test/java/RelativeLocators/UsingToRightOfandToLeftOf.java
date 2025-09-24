package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingToRightOfandToLeftOf {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Identify  cart link
		WebElement cart = driver.findElement(By.linkText("Cart"));
		
		//Using cart Identify "login" btn and click on it
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(cart)).click();
		Thread.sleep(30000);
		
		//Navigate back to home page
		driver.navigate().back();
		Thread.sleep(30000);
		
		//Identify cart link
	    WebElement cart_01 = driver.findElement(By.linkText("Cart"));
	    
	    //Using cart Identify "Become a  sellor" and click on it
	    driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(cart_01)).click();
	    Thread.sleep(30000);
	    
	    driver.quit();

	}

}
