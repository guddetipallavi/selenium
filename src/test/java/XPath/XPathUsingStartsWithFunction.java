package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;

public class XPathUsingStartsWithFunction {
public static void main(String[] args) {
	
	//Launch the browser
	WebDriver driver = new ChromeDriver();
	
	//Maximize the window
	driver.manage().window().maximize();
	
	//Navigate to an application
	driver.get("https://www.amazon.in/");
	
	driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]")).sendKeys("toys");
	
	driver.findElement(By.xpath("//span[starts-with(@class,'nav-search-sub')]")).click();
	
	driver.quit();
}
}
