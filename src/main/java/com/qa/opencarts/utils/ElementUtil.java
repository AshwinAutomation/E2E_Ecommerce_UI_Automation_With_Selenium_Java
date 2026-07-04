package com.qa.opencarts.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.opencarts.exceptions.ElementExceptions;

import io.qameta.allure.Step;

public class ElementUtil {

	private WebDriver driver;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getElementBy(By locator) {
		return driver.findElement(locator);
	}

	public List<WebElement> getElements(By locators) {
		return driver.findElements(locators);
	}

	public void doSendKeys(By locator, CharSequence... value) {
		if (value == null) {
			throw new ElementExceptions("invalid Value");
		}
		getElementBy(locator).clear();
		getElementBy(locator).sendKeys(value);
	}

	public void doClick(By locator) {
		getElementBy(locator).click();
	}

	public String doElementGetText(By locator) {
		return getElementBy(locator).getText();
	}

	@Step("waiting for isElementDisplay: {0}")
	public boolean isElementDisplay(By locator) {
		try {
			return getElementBy(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			e.getMessage();
			return false;
		}
	}

	public boolean isElementEnabled(By locator) {
		try {
			return getElementBy(locator).isEnabled();
		} catch (NoSuchElementException e) {
			e.getMessage();
			return false;
		}
	}

	public boolean isElementSelected(By locator) {
		try {
			return getElementBy(locator).isSelected();
		} catch (NoSuchElementException e) {
			e.getMessage();
			return false;
		}
	}

	public String getDomElementAttributeValue(By locator, String attributeName) {
		return getElementBy(locator).getDomAttribute(attributeName);
	}

	public String getDomElementPropertyValue(By locator, String attributeName) {
		return getElementBy(locator).getDomProperty(attributeName);
	}

	public int elementsCount(By locator) {
		return getElements(locator).size();
	}

	public List<String> getElementsTextList(By locator) {
		List<WebElement> elements = getElements(locator);
		List<String> elementList = new ArrayList<String>();
		for (WebElement elementText : elements) {
			String text = elementText.getText();
			if (text.length() != 0) {
				elementList.add(text);
			}
		}
		return elementList;

	}

	// =====Static and Dynamic drop-down generic methods =====//

	public void doSelectByIndex(By locator, int index) {
		Select select = new Select(getElementBy(locator));
		select.selectByIndex(index);
	}

	public void doSelectByValue(By locator, String value) {
		Select select = new Select(getElementBy(locator));
		select.selectByValue(value);
	}

	public void doSelectByVisibleText(By locator, String text) {
		Select select = new Select(getElementBy(locator));
		select.selectByVisibleText(text);
		;
	}

	public int dropdownOptionCount(By locator) {
		Select select = new Select(getElementBy(locator));
		return select.getOptions().size();
	}

	public List<String> doSelectAllOptions(By locator) {
		Select select = new Select(getElementBy(locator));
		List<WebElement> options = select.getOptions();
		List<String> values = new ArrayList<String>();
		for (WebElement element : options) {
			String text = element.getText();
			values.add(text);
		}
		return values;
	}

	public void selectAnyDropdownUsingDefaultMethod(By locator, String elementText) {
		Select select = new Select(getElementBy(locator));
		List<WebElement> options = select.getOptions();
		for (WebElement element : options) {
			String text = element.getText();
			if (text.contains(elementText)) {
				element.click();
				break;
			}
		}
	}

	public void selectAnyDropdownWithoutUsingDefaultMethod(By locator, String elementText) {
		List<WebElement> options = getElements(locator);
		for (WebElement element : options) {
			String text = element.getText();
			if (text.contains(elementText)) {
				element.click();
				break;
			}
		}
	}

	// ===== Keyboard and Mouse operations =====//

	public void menuAndSubmenuHandle(By parentMenu, By childMenu) throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(getElementBy(parentMenu)).build().perform();
		Thread.sleep(2000);
		doClick(childMenu);
	}

	public void dragAndDrop(By source, By target) {
		Actions act = new Actions(driver);
		act.clickAndHold(getElementBy(source)).moveToElement(getElementBy(target)).release().perform();
	}

	public void dragAndDropUsingDefaultMethod(By source, By target) {
		Actions act = new Actions(driver);
		act.dragAndDrop(getElementBy(source), getElementBy(target)).build().perform();
	}

	public void contextClick(By locator) {
		Actions act = new Actions(driver);
		act.contextClick(getElementBy(locator)).build().perform();
	}

	public void partialScrollingToDownward() {
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).build().perform();
	}

	public void partialScrollingToUpward() {
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_UP).build().perform();
	}

	public void completeScrollingToDownward() {
		Actions act = new Actions(driver);
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).build().perform();
	}

	public void completeScrollingToUpward() {
		Actions act = new Actions(driver);
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME).build().perform();
	}

	public void scrollingUptoSpecificElement(By Locator) {
		Actions act = new Actions(driver);
		act.scrollToElement(getElementBy(Locator)).build().perform();
	}

	// =====Synchronization Methods =====//

	public WebElement WaitforElementPresent(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public WebElement WaitforElementVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	

	public List<WebElement> WaitforElementsVisible(int timeout,By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	public Alert waitforAlert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.alertIsPresent());
	}

	public String getAlertText(int timeout) {
		return waitforAlert(timeout).getText();
	}

	public void acceptAlert(int timeout) {
		waitforAlert(timeout).accept();
	}

	public void dismissAlert(int timeout) {
		waitforAlert(timeout).dismiss();
	}

	public void sendkeysAlert(int timeout, String value) {
		waitforAlert(timeout).sendKeys(value);
	}


	public String waitForGetTitle(int timeout, String title) {
		System.out.println("Title of login page :" + title);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleIs(title));
		} catch (TimeoutException e) {
			System.out.println("expected title value : " + title + "is not present");
		}
		return title;
	}

	@Step("waiting for page URL with expected Value: {1}")
	public String waitForGetURL(int timeout, String url) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(url));
		} catch (TimeoutException e) {
			System.out.println("expected url value : " + url + " is not present");
		}
		return url;
	}
	@Step("waiting for page window with expected Value: {1}")
	public boolean WaitForWindow(int timeout, String expectedNoOfWindow) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(expectedNoOfWindow));
		} catch (TimeoutException e) {
			System.out.println("expected no of windows are not correct"); 	
		}
		return false;
	}

	public boolean WaitForFrame(int timeout, String expectedNoOfFrame) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(expectedNoOfFrame));
		} catch (TimeoutException e) {
			System.out.println("expected no of windows are not correct");
		}
		return false;
	}

	
	public List<WebElement> waitForElementsPresence(int timeout, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	public void clickElementWhenReddy(int timeout, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

}
