package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class ProductInfoPageTest extends BaseTest {

	@BeforeClass
	public void productInfoSetup() {
		accountsPage= loginPage.doLogin(prop.getProperty("username"), prop.getProperty("userpassword"));
	}

	@Test
	public void productInfoPageImages() {
		searchResultPage = accountsPage.doSearch("Macbook");
		productInfoPage = searchResultPage.selectProduct("MacBook Pro");
		int ActualImageCount = productInfoPage.getProductImagesCount();
		System.out.println("ActualImageCount : " + ActualImageCount);
		Assert.assertEquals(ActualImageCount, 4);

	}

	@DataProvider
	public Object[][] getProducts() {
		return new Object[][] {
			{"Macbook","MacBook Pro"},
//			{"HTC","HTC Touch HD"},
//			{"SAMSUNG","Samsung Galaxy Tab 10.1"}
		};
	}

	@Test(dataProvider = "getProducts")
	public void productHeader(String key,String value) {
		searchResultPage = accountsPage.doSearch(key);
		productInfoPage = searchResultPage.selectProduct(value);
		String actualHeader = productInfoPage.getProdctInfoPageHeader();
		Assert.assertEquals(actualHeader, value);
	}
	

	@Test(dataProvider = "getProducts")
	public void validateAddToCart(String key,String value) {
		searchResultPage = accountsPage.doSearch(key);
		productInfoPage = searchResultPage.selectProduct(value);
		String actualText = productInfoPage.selectProdctToAddToCart("2");
		System.out.println("actualText :" + actualText);
		Assert.assertEquals(actualText,"shopping cart");
		productInfoPage.clickOnShoopingCart();
	}
	
	@Test(dataProvider = "getProducts")
	public void productInformstion(String key,String value) {
		searchResultPage = accountsPage.doSearch(key);
		productInfoPage= searchResultPage.selectProduct(value);
		productInfoPage.selectProdctToAddToCart("2");
		productInfoPage.clickOnShoopingCart();
		productInfoPage.getProcuctsData();
		
	}
}
