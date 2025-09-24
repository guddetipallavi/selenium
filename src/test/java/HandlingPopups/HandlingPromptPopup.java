package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPromptPopup {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		
		//Identify the prompt btn and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
		
		//Switch the driver control to prompt popup
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.sendKeys("selenium");
		al.accept();
		Thread.sleep(3000);
		
		//Identify the result and print the text
		WebElement res = driver.findElement(By.id("result"));
		System.out.println(res.getText());
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
