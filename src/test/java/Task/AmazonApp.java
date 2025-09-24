package Task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonApp {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		
		//Identify the  kids element
		WebElement women = driver.findElement(By.xpath("//a[text()='Women']"));
		
		//Create an object for actions class
		Actions act = new Actions(driver);
		
		//Mouse overing to kids element
		act.moveToElement(women).perform();
		Thread.sleep(3000);
	
		
		WebElement click = driver.findElement(By.xpath("//a[text()='Tops']"));
		act.click(click).perform();
		Thread.sleep(3000);
		
		//Identify the sortby element
		WebElement sort = driver.findElement(By.xpath("//div[@class=\"sort-sortBy\"]"));
		act.moveToElement(sort).perform();
		Thread.sleep(3000);
		
		WebElement click1 = driver.findElement(By.xpath("//label[text()=\"What's New\"]"));
		act.click(click1).perform();
		Thread.sleep(3000);
		
		//Take screenshot of the webpage
		//Downcast takesscreenshot<<i>> with Webdriver<<i>> reference variable
		TakesScreenshot ts =(TakesScreenshot) driver;
		
		//Take the screenshot with temp file
		File scr = ts.getScreenshotAs(OutputType.FILE);
		
		//Create a new empty file it is permanent file
		File dest = new File("./Ss/myntra.png");
		
		//Copy screenshot from src to dest
		FileUtils.copyFile(scr, dest);
		
		WebElement price = driver.findElement(By.xpath("(//h3[text()='HERE&NOW'])[1]/../descendant::div[@class=\"product-price\"]/descendant::span[@class=\"product-discountedPrice\"]"));
		System.out.println(price.getText());
		
		
		//close the browser
		driver.quit();
		
	}

}
