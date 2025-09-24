package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethods {
	public static void main(String[] args) {
		
		//Launch the Browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		
		//Identify forgot password link
		WebElement FP_Ele = driver.findElement(By.linkText("Forgotten password?"));
		
		//Identify the text
		System.out.println("Visible Text : "+FP_Ele.getText());
		
		//Fetch the tag name
		System.out.println("Tagname :"+FP_Ele.getTagName());
		
		//Fetch the attribute value
		System.out.println("Attribute Value :"+FP_Ele.getAttribute("id"));
		
		//Fetch the size of the element
				System.out.println("size (Dimension class) of the element:"+FP_Ele.getSize());
				
				//Fetch the location of the element
				System.out.println("Location (Point class) of the element:"+FP_Ele.getLocation());
				
				//Fetch the size and loc of the element
				System.out.println(FP_Ele.getRect().getDimension());
				System.out.println(FP_Ele.getRect().getPoint());
				
				//Fetch the css value
				System.out.println(FP_Ele.getCssValue("color"));
			
				
				//Close the browser
				driver.quit();


	}

}
