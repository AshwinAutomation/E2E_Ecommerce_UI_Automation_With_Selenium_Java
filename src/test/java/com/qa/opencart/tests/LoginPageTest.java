package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class LoginPageTest extends BaseTest {

	@Test
	public void loginPageTitleValidation() {
		String actualTitle = loginPage.getLoginPageTitle();
		Assert.assertEquals(actualTitle, "Account Login");
	}

	@Test
	public void loginPagerUrlValidation() {
		String loginPageURL = loginPage.getLoginPageURL();
		Assert.assertTrue(loginPageURL.contains("account/login"));
	}

	@Test
	public void loginPageForgotPasswordLinkValidation() {
		boolean forgotPasswordLinkExist = loginPage.isForgotPasswordLinkExist();
		Assert.assertTrue(forgotPasswordLinkExist);
	}

	@Test
	public void loginPageHeaderValidation() {
		boolean headerExist = loginPage.isHeaderExist();
		Assert.assertTrue(headerExist);
	}

	@Test
	public void loginTest() {
		accountsPage= loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
		accountsPage.isLogoutLinkExist();
	}
}
