package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencarts.utils.ElementUtil;

public class LoginPage {

	private WebDriver driver;
	private ElementUtil elementUtli;

	// constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		elementUtli = new ElementUtil(driver);
	}

	// private By locators : page object or Page Elements
	private final By enterEmailID = By.id("input-email");
	private final By enterPassword = By.id("input-password");
	private final By loginButton = By.xpath("//input[@type='submit']");
	private final By forgottenPasswordLink = By.partialLinkText("Forgotten Password");
	private final By header = By.tagName("h2");
	private final By registerLink = By.linkText("Register");

	// page methods
	public String getLoginPageTitle() {
		String title = elementUtli.WaitForGetTitle(AppConstants.DEFAULT_SHORT_WAIT, AppConstants.LOGIN_PAGE_TITLE);
		ChainTestListener.log("Login Page Title :" + title);
		return title;
	}

	public String getLoginPageURL() {
		String pageURL = elementUtli.WaitForGetURL(AppConstants.DEFAULT_SHORT_WAIT, AppConstants.LOGIN_PAGE_URL);
		ChainTestListener.log("Login Page pageURL :" + pageURL);
		return pageURL;
	}

	public boolean isForgotPasswordLinkExist() {
		return elementUtli.isElementDisplay(forgottenPasswordLink);
	}

	public boolean isHeaderExist() {
		return elementUtli.isElementDisplay(header);
	}

	public AccountsPage doLogin(String username, String password) {
		elementUtli.WaitforElementVisible(enterEmailID, 5).sendKeys(username);
		elementUtli.WaitforElementVisible(enterPassword, 5).sendKeys(password);
		elementUtli.WaitforElementVisible(loginButton, 5).click();
		return new AccountsPage(driver);
	}
	
	public RegisterPage navigateToRegisterPage() {
		 elementUtli.WaitforElementVisible(registerLink, 2).click();
		 return new RegisterPage(driver);
	}
}
