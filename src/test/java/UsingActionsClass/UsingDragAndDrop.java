package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingDragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//Identify  Debit side Amount element and drag and drop
		WebElement drag = driver.findElement(By.id("fourth"));
		WebElement drop = driver.findElement(By.id("amt7"));
		
		//Create an object for the action class
		Actions act = new Actions(driver);
		act.dragAndDrop(drag, drop).perform();
		Thread.sleep(3000);
		
		//Identify Debit side Account element and drag and drop
		WebElement bank = driver.findElement(By.id("credit2"));
		WebElement bank1 = driver.findElement(By.id("bank"));
		act.dragAndDrop(bank, bank1).perform();
		Thread.sleep(3000);
		
		//Identify Credit side Amount element and drag and drop
		WebElement dragable = driver.findElement(By.id("fourth"));
		WebElement dropable = driver.findElement(By.id("amt8"));
		act.dragAndDrop(dragable, dropable).perform();
		Thread.sleep(3000);
		
		//Identify Credit side Account and drag and drop
		WebElement sales = driver.findElement(By.id("credit1"));
		WebElement sales1 = driver.findElement(By.id("loan"));
		act.dragAndDrop(sales, sales1).perform();
		Thread.sleep(3000);
		
		WebElement perfect = driver.findElement(By.xpath("//a[text()='Perfect!']"));
		System.out.println(perfect.getText());
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
	}

}
