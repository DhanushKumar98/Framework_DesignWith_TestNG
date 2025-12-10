package com.ITestLisner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.base.BaseClass;

public class ITestListenerClass extends BaseClass implements ITestListener{
	
	
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	@Override
	public void onTestFailure(ITestResult result) {
		
		String methodName = result.getName();
		String path = BaseClass.takeScreenshot(methodName);
		
		System.out.println("Test Failed: "+methodName);
		System.out.println("Screenshot: "+path);
		
		try {
			extentTest.get().fail("Test Failed: "+methodName);
			extentTest.get().addScreenCaptureFromPath(path);
		}catch(Exception e) {
			
		}
		
		
	}
	

	
	
	
	
	
	
	
	
	

}
