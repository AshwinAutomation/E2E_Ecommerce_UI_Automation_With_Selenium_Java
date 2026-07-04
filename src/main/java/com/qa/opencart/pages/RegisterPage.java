package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencarts.utils.ElementUtil;

public class RegisterPage {

	private WebDriver driver;
	private ElementUtil elementUtli;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		this.elementUtli = new ElementUtil(driver);
	}

	/*
	 * private By locators : page object or Page Elements
	 */
	private final By registerHeader = By.cssSelector("div#content h1");
	private final By register_firstName = By.name("firstname");
	private final By register_lastName = By.id("input-lastname");
	private final By register_email = By.id("input-email");
	private final By register_telephone = By.id("input-telephone");
	private final By register_passowrd = By.id("input-password");
	private final By register_ConfirmPassowrd = By.id("input-confirm");
	private final By register_agree = By.name("agree");
	private final By register_submit = By.cssSelector("input[type='submit']");
	private final By logout = By.linkText("Logout");
	private final By register = By.linkText("Register");

	/*
	 *  Register Page Method
	 */
	public String getRegisterPageTitle() {
		String title = elementUtli.waitForGetTitle(AppConstants.DEFAULT_SHORT_WAIT, AppConstants.LOGIN_PAGE_TITLE);
		return title;
	}
	
	public String getRegisterPageHeader() {
		return elementUtli.doElementGetText(registerHeader);
	}
	
	
	public String registerNewUser(String firstName,String lastName,String email,String telephone,String password) {
		elementUtli.WaitforElementVisible(register_firstName, 5);
		elementUtli.doSendKeys(register_firstName, firstName);
		elementUtli.WaitforElementVisible(register_lastName, 5);
		elementUtli.doSendKeys(register_lastName, lastName);
		elementUtli.WaitforElementVisible(register_email, 5);
		elementUtli.doSendKeys(register_email, email);
		elementUtli.WaitforElementVisible(register_telephone, 5);
		elementUtli.doSendKeys(register_telephone, telephone);
		elementUtli.WaitforElementVisible(register_passowrd, 5);
		elementUtli.doSendKeys(register_passowrd, password);
		elementUtli.WaitforElementVisible(register_ConfirmPassowrd, 5);
		elementUtli.doSendKeys(register_ConfirmPassowrd, password);
		elementUtli.WaitforElementVisible(register_agree, 5);
		elementUtli.doClick(register_agree);
		elementUtli.WaitforElementVisible(register_submit, 5);
		elementUtli.doClick(register_submit);
		String successMessage= elementUtli.WaitforElementVisible(registerHeader, 5).getText();
		elementUtli.WaitforElementVisible(logout, 5);
		elementUtli.doClick(logout);
		elementUtli.WaitforElementVisible(register, 5);
		elementUtli.doClick(register);
		return successMessage;
	}
}
