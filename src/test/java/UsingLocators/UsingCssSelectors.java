package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectors {
	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver=new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/login");
		//Identify the search textfield and pass the text
		driver.findElement(By.cssSelector("input[value=\"Search store\"]")).sendKeys("Mobile");
		//Identify the search button and click on it
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(3000);
		//Close the browser
		driver.quit();


}
}

