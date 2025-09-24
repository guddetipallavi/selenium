package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByContains {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify forgotten password link and click on it
		//Using xpath by contains-->Using text
		driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
		
		//Identify TF and pass the phno
		//Using xpath by contains -->Using Attriute
		driver.findElement(By.xpath("//input[contains(@placeholder,'Email ')]")).sendKeys("9949027564");
		
		//Identify search btn and click on it
		driver.findElement(By.xpath("//button[contains(@id,\"di\")]")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
