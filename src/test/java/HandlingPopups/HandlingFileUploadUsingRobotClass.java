package HandlingPopups;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingFileUploadUsingRobotClass {
	public static void main(String[] args) throws InterruptedException, AWTException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://the-internet.herokuapp.com/upload");
		
		//Identify the file upload
		WebElement upload = driver.findElement(By.id("file-upload"));
		
		//Create an object foe actions class
		Actions act = new Actions(driver);
		act.click(upload).perform();
		Thread.sleep(3000);
		
		//Select the file from local system
		StringSelection str =  new StringSelection("C:\\Users\\pallavi\\OneDrive\\Desktop\\10.jpg");
		
		//Copy the file to clipboard
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		Thread.sleep(3000);
		
		//Using robot class paste the file path and click on enter
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		//close the browser
		driver.quit();
		
	}

}
