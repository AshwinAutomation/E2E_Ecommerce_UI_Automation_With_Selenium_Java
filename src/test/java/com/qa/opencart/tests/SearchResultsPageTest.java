package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class SearchResultsPageTest extends BaseTest {

	@BeforeClass
	public void SearchResultSetup() {
		accountsPage= loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
	}
	
	@Test
	public void searchText() {
		searchResultPage = accountsPage.doSearch("Macbook");
		productInfoPage = searchResultPage.selectProduct("MacBook Pro");
		String actualHeader =productInfoPage.getProdctInfoPageHeader();
		Assert.assertEquals(actualHeader, "MacBook Pro");
	}
}
