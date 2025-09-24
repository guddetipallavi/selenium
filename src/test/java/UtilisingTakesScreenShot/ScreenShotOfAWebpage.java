package UtilisingTakesScreenShot;



import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.io.FileHandler;


public class ScreenShotOfAWebpage {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.swiggy.com/");
		Thread.sleep(3000);
		
		//Take the screenshot of the webpage
		//step-1: Downcast takescreenshot<<i>> with the webdriver<<i>> reference variable
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//step-2: Take the screenshot and store it in the temp file
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		//step-3: Create a new empty file
		File dest = new File("./Pallavi/Swiggy.png");
		
		//step-4: Copy the screenshot from src to dest
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);
		
		//close the browser
		driver.quit();
	}

}
