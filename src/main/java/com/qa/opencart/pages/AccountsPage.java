package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencarts.utils.ElementUtil;

public class AccountsPage {

	private WebDriver driver;
	private ElementUtil elementUtli;

	public AccountsPage(WebDriver driver) {
		this.driver = driver;
		this.elementUtli = new ElementUtil(driver);
	}

	private final By headers = By.cssSelector("div#content>h2");
	private final By logoutLink = By.linkText("Logout");
	private final By searchTextbox = By.name("search");
	private final By searchButton = By.xpath("//div[@id='search']//child::button");

	public String getAccountsPageTitle() {
		String title = elementUtli.waitForGetTitle(AppConstants.DEFAULT_SHORT_WAIT, AppConstants.ACCOUNTS_PAGE_TITLE);
		return title;
	}

	public String getAccountsPageURL() {
		String pageURL = elementUtli.waitForGetURL(AppConstants.DEFAULT_SHORT_WAIT, AppConstants.ACCOUNTS_PAGE_URL);
		return pageURL;
	}

	public List<String> getAccountsPageHeaders() {
		List<WebElement> headersList = elementUtli.waitForElementsPresence(AppConstants.DEFAULT_SHORT_WAIT, headers);
		List<String> headersName = new ArrayList<String>();
		for (WebElement header : headersList) {
			String text = header.getText();
			headersName.add(text);
		}
		return headersName;
	}

	public boolean isLogoutLinkExist() {
		return elementUtli.isElementDisplay(logoutLink);
	}

	public SearchResultsPage doSearch(String value) {
		WebElement element = elementUtli.WaitforElementVisible(searchTextbox, AppConstants.DEFAULT_SHORT_WAIT);
		element.clear();
		element.sendKeys(value);
		elementUtli.doClick(searchButton);
		return new SearchResultsPage(driver);
	}
}
