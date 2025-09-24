package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXPathByAxes {
	public static void main(String[] args) {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Identify search TF and pass the text
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		
		//Identify the dynamic element and print
		WebElement price = driver.findElement(By.xpath("//div[text()='vivo T4R 5G (Twilight Blue, 128 GB)']/ancestor::div[@class=\"yKfJKb row\"]/descendant::div[@class=\"Nx9bqj _4b5DiR\"]"));
		
		//Using Parent and Child axes
		//  //div[text()='REDMI A3X (Olive Green, 128 GB)']/parent::div/parent::div/child::div[@class="col col-5-12 BfVC2z"]/child::div/child::div/child::div[@class="Nx9bqj _4b5DiR"]
		
		
		//Using following and preceding sibling
		// /html/head/link/following-sibling::meta/following-sibling::script/preceding-sibling::link
		System.out.println(price.getText());
		
		//close the browser
		driver.quit();
			}

}
