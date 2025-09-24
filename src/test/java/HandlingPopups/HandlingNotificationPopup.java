package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingNotificationPopup {
	public static void main(String[] args) throws InterruptedException {
		
		//Disabiling or avoiding Notification
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-geolocation");
		
		//Launch the browser
		WebDriver driver = new ChromeDriver(opt);
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/browserNot?sublist=0");
		Thread.sleep(3000);
		
		//Identify the notification btn and click on it
		driver.findElement(By.id("browNotButton")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}

}
