package com.runner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.ITestListeners.ExtentManager;
import com.ITestListeners.ITestListenerClass;
import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;

@Listeners(ITestListenerClass.class)
public class TestNGRunnerClass {

	private PageObjectManager pageObjectManager;

	@BeforeSuite
	public void initExtent() {
		ExtentManager.getReport();
	}
	
	
	
	
	@Parameters({ "browser", "url" })
	@BeforeClass
	public void setUp(String browserName, String url) {
		// launchBrowser(pageObjectManager.getFileReaderManager().getDataProperty("browser"));
		// launchUrl(pageObjectManager.getFileReaderManager().getDataProperty("url"));
		BaseClass.launchBrowser(browserName);
		BaseClass.launchUrl(url);
		pageObjectManager = new PageObjectManager();

	}

//	@Test
//	public void LoginPageTest() {
//		ExtentReport_Test.extenttest = extentReports
//				.createTest("LOGIN - VALID CREDENTIALS",
//						"PRODUCT STORE APPLICATION TEST : "
//								+ Thread.currentThread().getStackTrace()[1].getMethodName().toString())
//				.assignCategory("REGRESSION").assignAuthor("DHAUSHKUMAR").assignDevice("chrome")
//				.info("VERIFY USER CAN LOGIN WITH VALID CREDENTIALS SUCCESSFULLY");
//		ExtentReport_Test.extenttest.info("User Should Click on Login Feature Button");
//		pageObjectManager.getLoginPageModule().clickOnLoginFeature();
//		ExtentReport_Test.extenttest.info("User Should Enter Valid Username");
//		pageObjectManager.getLoginPageModule().setUsername();
//		ExtentReport_Test.extenttest.info("User click Enter Valid Passeord");
//		pageObjectManager.getLoginPageModule().setPassword();
//		ExtentReport_Test.extenttest.info("User Should Click on Login Button");
//		pageObjectManager.getLoginPageModule().clickOnLoginButton();
//
//	}

	@Test(description = "Verify user can login with valid credentials")
	public void LoginPageTest() {
		BaseClass.getTest().info("User Should Click on Login Feature Button");
		pageObjectManager.getLoginPageModule().clickOnLoginFeature();
		BaseClass.getTest().info("User Should Enter Valid Username");
		pageObjectManager.getLoginPageModule().setUsername();
		BaseClass.getTest().info("User click Enter Valid Passeord");
		pageObjectManager.getLoginPageModule().setPassword();
		BaseClass.getTest().info("User Should Click on Login Button");
		pageObjectManager.getLoginPageModule().clickOnLoginButton();

	}

	@AfterClass
	public void tearDown() {
		BaseClass.terminateBrowser();
	}

}
