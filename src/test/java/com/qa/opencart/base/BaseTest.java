package com.qa.opencart.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.pages.SearchResultsPage;
import com.qa.opencart.pages.ShoppingCartPage;

import io.qameta.allure.Description;

//@Listeners(ChainTestListener.class) // used for chain test report
//@Listeners({ChainTestListener.class, TestAllureListeners.class})
public class BaseTest {
	protected WebDriver driver;
	DriverFactory driverfactory;
	protected Properties prop;
	protected LoginPage loginPage;
	protected AccountsPage accountsPage;
	protected SearchResultsPage searchResultPage;
	protected ProductInfoPage productInfoPage;
	protected ShoppingCartPage shoppingCartPage;
	protected RegisterPage registerPage;

	@Description("Launch Browser: {0}")
	@Parameters({ "browser" })
	@BeforeTest
	public void setUp(@Optional("chrome") String browserName) {
		driverfactory = new DriverFactory();
		prop = driverfactory.initProp();
		if (browserName != null) {
			prop.setProperty("browser", browserName);
		}
		driver = driverfactory.initializeDriver(prop);
		loginPage = new LoginPage(driver);
	}

	/*
	 * Used this method to attach screenshots in to chain test report
	 */
	@AfterMethod
	public void attachScreenshot(ITestResult result) {
		// for failed test cases
		if (!result.isSuccess()) {
			ChainTestListener.embed(driverfactory.getScreenshotFile(), "image/png");
		}
		// for passed test cases
		else {
			// ChainTestListener.embed(driverfactory.getScreenshotFile(), "image/png");
		}
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
