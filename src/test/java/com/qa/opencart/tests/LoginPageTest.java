package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("EP-101- Design the Opencart Login Page")
@Feature("F1: Opencart Login Feature")
@Story("S1: Develop Login core Feature")
public class LoginPageTest extends BaseTest {

	@Description("Login Page Title Validation")
	@Owner("Ashwin")
	@Severity(SeverityLevel.NORMAL)
	@Test
	public void loginPageTitleValidation() {
		String actualTitle = loginPage.getLoginPageTitle();
		System.out.println("actualTitle :" + actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}

	@Description("Login page URL Validation")
	@Owner("Ashwin")
	@Severity(SeverityLevel.NORMAL)
	@Test
	public void loginPagerUrlValidation() {
		String loginPageURL = loginPage.getLoginPageURL();
		Assert.assertTrue(loginPageURL.contains("account/login"));
	}

	@Description("Login Page forgot password link Validation")
	@Owner("Ashwin")
	@Severity(SeverityLevel.CRITICAL)
	@Test
	public void loginPageForgotPasswordLinkValidation() {
		boolean forgotPasswordLinkExist = loginPage.isForgotPasswordLinkExist();
		Assert.assertTrue(forgotPasswordLinkExist);
	}

	@Description("Login Page  Header Validation")
	@Owner("Ashwin")
	@Severity(SeverityLevel.NORMAL)
	@Test
	public void loginPageHeaderValidation() {
		boolean headerExist = loginPage.isHeaderExist();
		Assert.assertTrue(headerExist);
	}

	@Description("User able to login to the application")
	@Owner("Ashwin")
	@Severity(SeverityLevel.BLOCKER)
	@Test
	public void loginTest() {
		accountsPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
		accountsPage.isLogoutLinkExist();
	}
}
