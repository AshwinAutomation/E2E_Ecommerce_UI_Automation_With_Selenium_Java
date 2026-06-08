package com.qa.opencarts.utils;

import java.util.Iterator;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavascriptUtil {

	private WebDriver driver;
	private JavascriptExecutor js;
	
	public JavascriptUtil(WebDriver driver) {
		this.driver=driver;
		this.js = (JavascriptExecutor) driver;
	}
	
	public void flash(WebElement element) {
		String bgColor= element.getCssValue("backgroundColor");
		for (int i = 0; i < 7; i++) {
			
		}
	}
}
