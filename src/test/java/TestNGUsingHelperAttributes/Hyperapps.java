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

public class Hyperapps {

	@Test
	public void logintest() throws IOException {
		// step 01: Convert physical file to java object

		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		// step 02 : Create an object of properties
		Properties p = new Properties();
		// step 03 : Load the data from java object to properties object
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String email = p.getProperty("email");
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
		driver.findElement(By.id("username")).sendKeys(username);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(password);
		// identify the element and click on it
		driver.findElement(By.id("login")).click();

		// validate Home page
		Assert.assertEquals(driver.getTitle(), "Home", "Homepage is not displayed");

	}

	@Test
	public void loginwithemail() throws IOException {
		// step 01: Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		// step 02 : Create an object of properties
		Properties p = new Properties();
		// step 03 : Load the data from java object to properties object
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String email = p.getProperty("email");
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
		// identify email TF nd pass the text
		driver.findElement(By.id("email")).sendKeys(email);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(password);
		// identify the element and click on it
		driver.findElement(By.id("login")).click();

		// Validate Home page
		Assert.assertEquals(driver.getTitle(), "Home", "Homepage is not displayed");

	}

	@Test
	public void invalidpassword() throws IOException {
		// step 01: Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		// step 02 : Create an object of properties
		Properties p = new Properties();
		// step 03 : Load the data from java object to properties object
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String username = p.getProperty("username");
		String invalidpassword = p.getProperty("password");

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
		driver.findElement(By.id("username")).sendKeys(username);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(invalidpassword);
		// identify the element and click on it
		driver.findElement(By.id("login")).click();

		// Validation of home page
		Assert.assertEquals(driver.getTitle(), "Home", "Homepage is not displayed");
	}

	@Test

	public void invalidusername() throws IOException {
		// step 01: Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/Hyperapps.properties");
		// step 02 : Create an object of properties
		Properties p = new Properties();
		// step 03 : Load the data from java object to properties object
		p.load(fis);

		String browser = p.getProperty("browser");
		String url = p.getProperty("url");
		String invalidusername = p.getProperty("username");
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
		driver.findElement(By.id("username")).sendKeys(invalidusername);
		// Identify the password TF and pass the text
		driver.findElement(By.id("pass")).sendKeys(password);
		// identify the element and click on it
		driver.findElement(By.id("login")).click();

		// Validating home page
		Assert.assertEquals(driver.getTitle(), "Home", "Homepage is not displayed");

		driver.quit();

	}

}
