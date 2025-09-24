package TestNGUsingHelperAttributes;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HyperappsRegistrationform {

	@Test
	public void registrationform() throws Exception {
		// fetch the data from the property file
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		Properties p = new Properties();
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String username = p.getProperty("username");
		String password = p.getProperty("password");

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
		// identify username TF nd pass the text
		driver.findElement(By.id("email")).sendKeys(username);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(password);
		// identify login button and click on it
		driver.findElement(By.name("login")).click();

	}

	@Test
	public void AddTocart() throws Exception {
		// fetch the data from the property file
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		Properties p = new Properties();
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String username = p.getProperty("username");
		String password = p.getProperty("password");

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
		// identify username TF nd pass the text
		driver.findElement(By.id("email")).sendKeys(username);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(password);
		// identify login button and click on it
		driver.findElement(By.name("login")).click();

		// validate home page
		Assert.assertEquals(driver.getTitle(), "home", "Homepage is not displayed");

		// click on productname
		WebElement product = driver.findElement(By.id("product"));
		String productname = product.getText();
		product.click();

		// click on add to cart button
		driver.findElement(By.xpath("//button[text()='cart']")).click();

		// click on cart icon
		driver.findElement(By.linkText("cart")).click();

		// validate product in cart
		Assert.assertEquals(productname, "mobile", "product not added to cart");

	}

}
