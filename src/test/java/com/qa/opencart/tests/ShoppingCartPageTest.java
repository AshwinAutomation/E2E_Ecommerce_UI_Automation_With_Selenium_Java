package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class ShoppingCartPageTest extends BaseTest {

	@BeforeClass
	public void ShoppingCartCheckOutSetup() {
		accountsPage= loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
	}

	@Test
	public void shoppingCartPageHeader() {
		searchResultPage = accountsPage.doSearch("Macbook");
		productInfoPage = searchResultPage.selectProduct("MacBook Pro");
		productInfoPage.selectProdctToAddToCart("2");
		shoppingCartPage = productInfoPage.clickOnShoopingCart();
		String actualHeader = shoppingCartPage.getshoppingCartHeader();
		System.out.println(actualHeader);
		Assert.assertTrue(actualHeader.startsWith("Shopping Cart"));

	}
}
