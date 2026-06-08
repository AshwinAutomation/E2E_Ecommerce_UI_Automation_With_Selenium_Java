package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.errors.AppError;
import com.qa.opencarts.exceptions.FrameworkExceptions;

public class DriverFactory {

	public WebDriver driver;
	public Properties prop;

	/**
	 * This method initialize the driver on the basis of browser
	 * 
	 * @param browserName
	 * @return
	 */
	public WebDriver initializeDriver(Properties prop) {

		String browserName = prop.getProperty("browser");
		System.out.println("browserName :" + browserName);
		switch (browserName.trim().toLowerCase()) {
		case "chrome": {
			driver = new ChromeDriver();
			break;
		}
		case "firefox": {
			driver = new FirefoxDriver();
			break;
		}
		case "edge": {
			driver = new EdgeDriver();
			break;
		}
		case "safari": {
			driver = new SafariDriver();
			break;
		}
		case "IE": {
			driver = new InternetExplorerDriver();
			break;
		}
		default:
			System.out.println(AppError.INVALID_BROWSER_MESSAGE + ":" + browserName);
			throw new FrameworkExceptions("====invalid browser=====");
		}
		System.out.println(browserName);
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url").trim());
		return driver;
	}

	/**
	 * This method create and load the property file
	 * 
	 * @return
	 */
	public Properties initProp() {
		prop = new Properties();
		try {
			FileInputStream fi = new FileInputStream("./src/test/resources/config/config.properties");
			prop.load(fi);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return prop;

	}
}