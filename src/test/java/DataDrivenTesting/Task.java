package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {
	public static void main(String[] args) throws IOException, InterruptedException {
		
		//step 01: Convert physical file to java object
				FileInputStream fis = new FileInputStream("./src/test/resources/data1.properties");
				
				//step 02 : Create an object of properties
				Properties prop = new Properties();
				
				//step 03 : Load the data from java object to properties object
				prop.load(fis);
				
				//step 04 : Fetch the data from properties object using key
				String data = prop.getProperty("url");
				String data1 = prop.getProperty("browser");
				String data2 = prop.getProperty("email");
				String data3 = prop.getProperty("password");
				String data4 = prop.getProperty("timeouts");
				
				System.out.println(data);
				System.out.println(data1);
				System.out.println(data2);
				System.out.println(data3);	
				System.out.println(data4);
				
				//Launch the browser
				WebDriver driver = new ChromeDriver();
				
				//Maximize the window
				driver.manage().window().maximize();
				
				//Implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				//Navigate to an application
				driver.get(data);
				
				//Identify the  un TF and pass the text
				driver.findElement(By.id("email")).sendKeys(data2);
				Thread.sleep(3000);
				
				//Identify the pswd TF and pass the text
				driver.findElement(By.id("pass")).sendKeys(data3);
				Thread.sleep(3000);
				
				//Identify the login and click on it
				driver.findElement(By.name("login")).click();
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();
				
				
	}

}
