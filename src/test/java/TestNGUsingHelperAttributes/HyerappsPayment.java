package TestNGUsingHelperAttributes;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HyerappsPayment {

	@Test
	public void creditcardpayment() throws IOException {
		// fetch the data from the property file
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		Properties p = new Properties();
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String creditcardnumber = p.getProperty("creditcardnumber");
		String cvv = p.getProperty("cvv");
		String expireddate = p.getProperty("expireddate");
		String cardholdername = p.getProperty("cardholdername");

		// Launch the browser
		WebDriver driver = null;
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

		// Maximize the window
		driver.manage().window().maximize();
		// Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Navigate to an application
		driver.get(url);

		// click on pay button
		driver.findElement(By.id("pay")).click();
		// click on debit/credit card
		driver.findElement(By.id("card")).click();
		// enter credit card credientials
		driver.findElement(By.name("card")).sendKeys(creditcardnumber);
		driver.findElement(By.id("date")).sendKeys(expireddate);
		driver.findElement(By.id("cvv")).sendKeys(cvv);
		driver.findElement(By.id("name")).sendKeys(cardholdername);

		// click on pay now button
		driver.findElement(By.id("pay now")).click();

		// Validate payment successfully message
		String message = driver.findElement(By.id("confirmation")).getText();

		Assert.assertEquals(message, "TranctionSuccessfull", "Tranctionfailed");

		// close the browser
		driver.quit();

	}

}
