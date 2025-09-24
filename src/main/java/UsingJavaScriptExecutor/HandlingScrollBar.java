package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
		//Scroll the webpage using hardcoded coordinates
		//Step-1: Downcast JSE with webdriver reference variable
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//Step-2: Execute javaScript code
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(3000);
		
		//Identify the element
		WebElement connect = driver.findElement(By.xpath("//div[text()=\"Connect with Us\"]"));
		int xaxis = connect.getLocation().getX();
		int yaxis =connect.getLocation().getY();
		
		//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		
		//scroll the webpage using element reference variable
		//js.executeScript("arguments[0].scrollIntoView(true)",connect);
		
		//scroll till bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		
		//scroll till top of the webpage
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
	}

}
