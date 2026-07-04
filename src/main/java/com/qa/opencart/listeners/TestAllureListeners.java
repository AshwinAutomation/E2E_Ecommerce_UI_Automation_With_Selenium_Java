package com.qa.opencart.listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.opencart.factory.DriverFactory;

import io.qameta.allure.Attachment;

public class TestAllureListeners implements ITestListener {

	private static String getTestMethodName(ITestResult result) {
		return result.getMethod().getConstructorOrMethod().getName();
	}

	// Text Attachment for Allure
	@Attachment(value = "page screenshot", type = "image/png")
	public byte[] saveScreenshotPNG(WebDriver driver) {
		return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	}

	// Text Attachment for Allure
	@Attachment(value = "{0}", type = "text/plain")
	public String saveTextLog(String message) {
		return message;
	}

	// HTML Attachment for Allure
	@Attachment(value = "{0}", type = "text/html")
	public String attachHtml(String html) {
		return html;
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Execution Started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Execution Finished: " + context.getName());
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started: " + getTestMethodName(result));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + getTestMethodName(result));
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed: " + getTestMethodName(result));
		Object testClass = result.getInstance();
		if (DriverFactory.getDriver() instanceof WebDriver) {
			System.out.println("Screenshot captured for test cases: " + getTestMethodName(result));
			saveScreenshotPNG(DriverFactory.getDriver());
		}
		saveTextLog(getTestMethodName(result) + "failed and screenshot taken !");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + getTestMethodName(result));
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Test Failed but within success percentage: " + getTestMethodName(result));
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("Test Failed due to Timeout: " + getTestMethodName(result));
	}

}
