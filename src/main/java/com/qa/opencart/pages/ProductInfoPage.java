package com.qa.opencart.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencarts.utils.ElementUtil;

public class ProductInfoPage {

	private WebDriver driver;
	private ElementUtil elementUtli;
	private Map<String, String> productMap;

	public ProductInfoPage(WebDriver driver) {
		this.driver = driver;
		this.elementUtli = new ElementUtil(driver);
	}

	private final By header = By.tagName("h1");
	private final By productImages = By.cssSelector("div#content img");
	private final By productQuantity = By.name("quantity");
	private final By addToCartButton = By.cssSelector("button#button-cart");
	private final By shoppingCart = By.linkText("shopping cart");
	private final By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
	private final By productPriceData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");

	public String getProdctInfoPageHeader() {
		return elementUtli.WaitforElementVisible(header, AppConstants.DEFAULT_SHORT_WAIT).getText();

	}

	public int getProductImagesCount() {
		return elementUtli.WaitforElementsVisible(AppConstants.DEFAULT_MEDIUM_WAIT, productImages).size();
	}

	public String selectProdctToAddToCart(String value) {
		elementUtli.doSendKeys(productQuantity, value);
		elementUtli.WaitforElementVisible(addToCartButton, AppConstants.DEFAULT_SHORT_WAIT);
		elementUtli.doClick(addToCartButton);
		return elementUtli.WaitforElementVisible(shoppingCart, AppConstants.DEFAULT_SHORT_WAIT).getText();
	}

	public ShoppingCartPage clickOnShoopingCart() {
		elementUtli.doClick(shoppingCart);
		return new ShoppingCartPage(driver);
	}

	public void getProductMetaData() {
		List<WebElement> elementList = elementUtli.WaitforElementsVisible(AppConstants.DEFAULT_SHORT_WAIT,
				productMetaData);

		productMap = new HashMap<String, String>();

		for (WebElement element : elementList) {
			String metaData = element.getText();
			String[] meta = metaData.split(":");
			String metaKey = meta[0].trim();
			String metaValue = meta[1].trim();
			productMap.put(metaKey, metaValue);
			System.out.println("element :" + element);
		}
	}

	public void getProductPriceData() {
		List<WebElement> elementList = elementUtli.WaitforElementsVisible(AppConstants.DEFAULT_SHORT_WAIT,
				productPriceData);
		String price = elementList.get(0).getText();
		String exTaxValue = elementList.get(1).getText().split(":")[1].trim();
		System.out.println(price);
		productMap.put("productprice", price);
		productMap.put("exTax", exTaxValue);
	}
	
	public void getProcuctsData() {
		productMap = new HashMap<String, String>();
		getProductMetaData();
		getProductPriceData();
	}
}
