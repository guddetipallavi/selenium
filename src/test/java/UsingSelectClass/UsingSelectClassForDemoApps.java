package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingSelectClassForDemoApps {
	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/");
		
	     //Identify UI and click on it
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
		//Identify the dropdown and click on it
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		//Identify the multi select and click on it
		driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		
		//Identify dropdown
		WebElement dd = driver.findElement(By.id("select-multiple-native"));
		
		//Create an obj of select class
		Select s= new Select(dd);
		
		//Select the option with index
		s.selectByIndex(4);
		Thread.sleep(3000);
		
		//Select option by value
		s.selectByValue("Mens Cotton Jacket");
		Thread.sleep(3000);
		
		//select option by using visible text
		s.selectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		
		//Fetch all options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options)
		{
		System.out.println("options:"+ ele.getText());
		}
				
		Thread.sleep(3000);
				
		//Fetch the all selected options
		List<WebElement> all = s.getAllSelectedOptions();
		for(WebElement elem:all)
		{
		System.out.println("selected option:" +elem.getText());
		}
		Thread.sleep(3000);
				
		//Fetch the first selected option
		System.out.println("First selected option:"+s.getFirstSelectedOption().getText());
				
		//Check whether the DD is multi select DD
		System.out.println("Multi select DD:"+s.isMultiple());
		
		//Identify and click on add button
				driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//deselect the option with index
		s.deselectByIndex(4);
		Thread.sleep(3000);
		
		//deselect the option by value
		s.deselectByValue("Mens Cotton Jacket");
		Thread.sleep(3000);
		
		//deselect the option by using visible text
		s.deselectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		
		//deselect all options
		//s.deselectAll();
		//
		Thread.sleep(3000);
		
		//Identify and click on add button
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		
	}

}
