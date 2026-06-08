package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencarts.utils.CsvUtil;
import com.qa.opencarts.utils.ExcelUtil;

public class RegisterPageTest extends BaseTest {

	@BeforeClass
	public void registerPageSetup() {
		registerPage = loginPage.navigateToRegisterPage();
	}

	@Test
	public void validateRegisterPageTitle() {
		String actualTitle = registerPage.getRegisterPageTitle();
		Assert.assertEquals(actualTitle, "Register Account");
	}

	@Test
	public void validateRegisterPageHeader() {
		String actualHeader = registerPage.getRegisterPageHeader();
		Assert.assertEquals(actualHeader, "Register Account");
	}

//	@DataProvider
//	public Object[][] newUserRegisterDetail() {
//		return new Object[][] { { "Test1", "TestL", StringUtil.getRandomEmail(), "9999000012", "Test@1234" },
//				{ "Test2", "TestL2", StringUtil.getRandomEmail(), "9999000012", "Test@1234" },
//				{ "Test3", "TestL3", StringUtil.getRandomEmail(), "9999000012", "Test@1234" },
//				{ "Test4", "TestL4", StringUtil.getRandomEmail(), "9999000012", "Test@1234" },
//				{ "Test5", "TestL5", StringUtil.getRandomEmail(), "9999000012", "Test@1234" }, };
//	}

	@DataProvider
	public Object[][] getRegisterDataFromExcel() {
		ExcelUtil util = new ExcelUtil();
		Object[][] data = util.getTestData("RegisterPageTestData");
		return data;
	}
	
	@DataProvider
	public Object[][] getDataFromCSV() {
		CsvUtil util = new CsvUtil();
		Object[][] data= util.csvData("Register");
		return data;
	}

	@Test(dataProvider = "getRegisterDataFromExcel")
	public void validateRegisterNewUser(String firstName, String lastName, String email, String telephone,
			String password) {
		String actualMessage = registerPage.registerNewUser(firstName, lastName, email, telephone, password);
		Assert.assertEquals(actualMessage, "Your Account Has Been Created!");
	}

}
