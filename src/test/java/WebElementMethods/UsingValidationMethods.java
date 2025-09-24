package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationMethods {
	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Identify Search TF
		WebElement searchTF = driver.findElement(By.name("q"));
		
		//Check whether search Tf is displayed on the webpage
		if(searchTF.isDisplayed()) {
			searchTF.sendKeys("mobile");
		}else {
			System.out.println("Element is not displayed on the webpage");
		}
		//Identify Search btn
		WebElement searchBTN = driver.findElement(By.xpath("//*[name()='svg'][@width='24']"));
		
		//Check whether the search btn is enabled if enabled click on it
		if(searchBTN.isEnabled()) {
			searchBTN.click();
		}else {
			System.out.println("Search button is Disabled : Test fail");
		}
		
		//Identify Apple check box
		WebElement appleCB = driver.findElement(By.xpath("//div[text()='Apple']/../div[@class='XqNaEv']"));
		//click on the checkbox
		appleCB.click();
		Thread.sleep(5000);
		
		//check whether the check box is selected
		if(appleCB.isSelected()) {
			System.out.println("apple check box is selected");
			
		}
		else {
			System.out.println("apple check box is not selected");
		}
	}

}
