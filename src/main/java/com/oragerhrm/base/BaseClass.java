package com.oragerhrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	protected static Properties prop;
	protected static WebDriver driver;

	// load the Configuration file
	@BeforeSuite
	public void Loadconfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
	}

	@BeforeMethod
	public void setup() throws IOException {
		System.out.println("setting up WebDriver for : " + this.getClass().getSimpleName());
		LaunchBrowser();
		configuationBrowser();
		staticwait(2);

	}

	// Initialize the WebDriver based on browser defined in config.properties file
	private void LaunchBrowser() {
		String browser = prop.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else

		{
			throw new IllegalArgumentException("Browser not supported  " + browser);
		}
	}

	// configure bowser setting waits, maximize,Navigate to URL
	private void configuationBrowser() {
		// implicit wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// maximize webdriver
		driver.manage().window().maximize();

		// Navigate to URL
		try {
			driver.get(prop.getProperty("url").trim());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to navigate to the URL :" + e.getMessage());
		}

	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println("Unable to quite the driver :" + e.getMessage());
			}
		}
	}
	//Static wait pause
	public void staticwait(int second) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(second));
	}

}
