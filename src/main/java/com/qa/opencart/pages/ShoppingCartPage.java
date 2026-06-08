package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencarts.utils.ElementUtil;

public class ShoppingCartPage {
	private WebDriver driver;
	private ElementUtil elementUtli;

	public ShoppingCartPage(WebDriver driver) {
		this.driver = driver;
		elementUtli = new ElementUtil(driver);
	}
	
	private final By checkoutLink = By.linkText("Checkout");
	private final By shoppingCattPageHeader = By.cssSelector("div#content h1");
	
	public String getshoppingCartHeader() {
		return elementUtli.doElementGetText(shoppingCattPageHeader);
	}
	
	public boolean checkOutLinkClickable() {
		return elementUtli.isElementDisplay(checkoutLink);
	}
}
