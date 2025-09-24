package Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLink {
	public static void main(String[] args) throws InterruptedException {
		 
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(30000);
		
		//Identify search TF and pass the text
	    driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	    Thread.sleep(30000);
	    
	    //Identify 
	    driver.findElement(By.xpath("//section[text()='Link']")).click();
	    Thread.sleep(30000);
	    
	    driver.findElement(By.xpath("//a[contains(text(),'Beauty')]")).click();
	    Thread.sleep(30000);
	    
	    WebElement price = driver.findElement(By.xpath("//p[text()='$5-$30']"));
	    System.out.println(price.getText());


	    driver.quit();
		
		
	}

}
