package UsingLocators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocators {
	public static void main(String[] args) throws InterruptedException {
		// Launch the browser
		WebDriver driver = new ChromeDriver();
		//Maximize the window
		driver.manage().window().maximize();
		//naviagte the application
		driver.get("https://www.facebook.com/");
		//Identify the forgotten password link and click on it
		driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(3000);
		driver.quit();
		
	}



}
