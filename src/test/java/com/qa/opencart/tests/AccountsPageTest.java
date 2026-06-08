package com.qa.opencart.tests;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class AccountsPageTest extends BaseTest {

	@BeforeClass
	public void aacountsPageSetup() {
		accountsPage = loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
	}

	@Test
	public void AccountsPageTitleValidation() {
		String actualTitle = accountsPage.getAccountsPageTitle();
		Assert.assertEquals(actualTitle, "My Account");
	}

	@Test
	public void AccountsPagerUrlValidation() {
		String loginPageURL = accountsPage.getAccountsPageURL();
		Assert.assertTrue(loginPageURL.contains("route=account/account"));
	}

	@Test
	public void accountsPagelogoutLinkValidation() {
		boolean logoutLinkExist = accountsPage.isLogoutLinkExist();
		Assert.assertTrue(logoutLinkExist);
	}

	@Test
	public void validateAccountsPageHeaders() {
		List<String> actualHeaders = accountsPage.getAccountsPageHeaders();
		System.out.println("headers : " + actualHeaders);
		Assert.assertEquals(actualHeaders.size(), AppConstants.ACCOUNTS_PAGE_HEADER_COUNT);
		Assert.assertEquals(actualHeaders, AppConstants.EXPECTED_ACCOUNTS_PAGE_HEADER_LISTS);
	}

	@Test
	public void validateSerachField() {
		accountsPage.doSearch("mac book");
	}
}
