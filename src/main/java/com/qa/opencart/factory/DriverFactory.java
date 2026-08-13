package com.qa.opencart.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	public OptionsManager optionManager;

	/**
	 * This method initialize the driver on the basis of browser
	 * 
	 * @param browserName
	 * @return
	 */
	public WebDriver initializeDriver(Properties prop) {
		String browserName = prop.getProperty("browser");
		System.out.println("browserName :" + browserName);
		optionManager = new OptionsManager(prop);
		switch (browserName.trim().toLowerCase()) {
		case "chrome": {
			// driver = new ChromeDriver();
			tlDriver.set(new ChromeDriver(optionManager.getChromeOption()));
			break;
		}
		case "firefox": {
			// driver = new FirefoxDriver();
			tlDriver.set(new FirefoxDriver(optionManager.getFirefoxOption()));
			break;
		}
		case "edge": {
			// driver = new EdgeDriver();
			tlDriver.set(new EdgeDriver(optionManager.getEdgeOption()));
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
		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		getDriver().get(prop.getProperty("url").trim());
		return getDriver();
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	/**
	 * This method create and load the property file
	 * 
	 * @return
	 */
	public Properties initProp() {
		prop = new Properties();
		FileInputStream fi = null;
		String envName = System.getProperty("env").trim().toLowerCase();

		try {
			if (envName == null) {
				System.out.println("no env is passed hence run in QA env");
				fi = new FileInputStream("./src/test/resources/config/config.qa.properties");

			}

			else {
				switch (envName) {
				case "qa": {
					fi = new FileInputStream("./src/test/resources/config/config.qa.properties");
					prop.load(fi);
					break;
				}
				case "dev": {

					fi = new FileInputStream("./src/test/resources/config/config.dev.properties");
					break;
				}
				case "uat": {

					fi = new FileInputStream("./src/test/resources/config/config.uat.properties");
					break;
				}
				case "prod": {

					fi = new FileInputStream("./src/test/resources/config/config.prod.properties");
					break;
				}
				default:
					throw new FrameworkExceptions("============Invalid ENV ===========: ");
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		try {
			prop.load(fi);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
	}

	/*
	 * this is use to local copy of driver
	 * 
	 */

	public static File getScreenshotFile() {
		TakesScreenshot ts = ((TakesScreenshot) getDriver());
		File srourceFile = ts.getScreenshotAs(OutputType.FILE);
		return srourceFile;

	}

	public static byte[] getScreenshotByte() {
		TakesScreenshot ts = ((TakesScreenshot) getDriver());
		byte[] srourceFile = ts.getScreenshotAs(OutputType.BYTES);
		return srourceFile;
	}

	public static String getScreenshotBase64() {
		TakesScreenshot ts = ((TakesScreenshot) getDriver());
		String srourceFile = ts.getScreenshotAs(OutputType.BASE64);
		return srourceFile;
	}
}
