package com.ITestListeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.base.BaseClass;

public class ExtentManager {

	public static ExtentReports extent;
	public  static String reportPath;

	public static ExtentReports getReport() {
		if (extent == null) {
			ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");

			extent = new ExtentReports();
			extent.attachReporter(spark);
			spark.config().setDocumentTitle("PRODUCT STORE APPLICATION ");
			spark.config().setReportName("DHANUSH KUMAR");
			
		}
		return extent;
	}

}
