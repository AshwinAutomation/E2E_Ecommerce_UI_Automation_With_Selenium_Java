package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencarts.utils.ElementUtil;

public class SearchResultsPage {

	private WebDriver driver;
	private ElementUtil elementUtli;

	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
		elementUtli = new ElementUtil(driver);
	}

	private final By productItems = By.cssSelector("div.product-thumb");
	private final By resultsHeader = By.cssSelector("div#content h1");

	public int getSearchResultsCount() {
		return elementUtli.waitForElementsPresence(AppConstants.DEFAULT_MEDIUM_WAIT, productItems).size();
	}

	public String getSearchResultsHeader() {
		return elementUtli.doElementGetText(resultsHeader);
	}
	
	public ProductInfoPage selectProduct(String productName) {
		elementUtli.doClick(By.linkText(productName));
		return new ProductInfoPage(driver);
	}
}
