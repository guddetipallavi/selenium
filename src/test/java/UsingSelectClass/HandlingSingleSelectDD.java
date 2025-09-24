package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public final class HandlingSingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Navigate to an application
		driver.get("https://www.amazon.in/");
		
		//Identify dropdown
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		
		//Create an obj of select class
		Select s = new Select(dd);
		
		//Select the option with index
		s.selectByIndex(7);
		Thread.sleep(3000);
		
		//Select option by value
		s.selectByValue("search-alias=computers");
		Thread.sleep(3000);
		
		//select option by using visible text
		s.selectByVisibleText("Grocery & Gourmet Foods");
		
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
		
		//close the browser
		driver.quit();
		

		

	}

}
