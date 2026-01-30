package com.ITestListeners;

import java.awt.Desktop;
import java.io.File;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.base.BaseClass;

public class ITestListenerClass implements ITestListener {

	// --------- Reusable Methods ---------------

//	private void attachScreenshot(ITestResult result, Status status, String message) {
//		try {
//			String screenshotPath = takeScreenshot(result.getMethod().getMethodName());
//			ExtentReport_Test.extenttest.log(status, result.getMethod().getMethodName() + " : " + message,
//					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//		} catch (Exception e) {
//			ExtentReport_Test.extenttest.log(status, "Screenshot capture failed: " + e.getMessage());
//		}
//	}

	private void attachScreenshot(ITestResult result, Status status, String message) {
		try {
			String screenshotPath = BaseClass.takeScreenshot(result.getMethod().getMethodName());
			BaseClass.getTest().log(status, result.getMethod().getMethodName() + " : " + message,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		} catch (Exception e) {
			if (BaseClass.getTest() != null) {
				BaseClass.getTest().log(Status.WARNING, "Screenshot capture failed : " + e.getMessage());
			}
		}
	}

	@AfterSuite
	@Override
	public void onFinish(ITestContext context) {
		ExtentManager.getReport().flush();

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		attachScreenshot(result, Status.PASS, "TEST PASSED");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		attachScreenshot(result, Status.FAIL, "TEST FAILED");
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = ExtentManager.getReport()
				.createTest("PRODUCT STORE APPLICATION TEST", result.getMethod().getMethodName().toString())
				.assignCategory("REGRESSION TESTING").assignAuthor("DHANUSHKUMAR").assignDevice("chrome,firefox,edge");
		BaseClass.setTest(test);
	}

}
