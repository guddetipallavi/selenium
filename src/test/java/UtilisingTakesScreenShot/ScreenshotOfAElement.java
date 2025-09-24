package UtilisingTakesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotOfAElement {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		//to find the element
		WebElement flipkart = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
		
		//Take the screenshot of temp file
		File src = flipkart.getScreenshotAs(OutputType.FILE);
		
		//Create a empty file of permanent file
		File dest = new File("./ElementSS/fk.png");
		
		//Copy ss from src to dest
		FileUtils.copyFile(src, dest);
		
		
		//close the browser
		driver.quit();
		
	}

}
