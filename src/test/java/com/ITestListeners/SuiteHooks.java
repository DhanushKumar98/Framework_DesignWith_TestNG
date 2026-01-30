package com.ITestListeners;

import java.awt.Desktop;
import java.io.File;

import org.testng.annotations.AfterSuite;

public class SuiteHooks {
	
	 @AfterSuite(alwaysRun = true)
	    public void openExtentReport() {
	        try {
	            if (ExtentManager.reportPath == null) {
	                System.out.println("Extent report path is null. Report not opened.");
	                return;
	            }

	            File reportFile = new File(ExtentManager.reportPath);

	            if (!reportFile.exists()) {
	                System.out.println("Extent report file not found.");
	                return;
	            }

	            if (Desktop.isDesktopSupported()
	                    && !System.getProperty("os.name").toLowerCase().contains("linux")) {

	                Desktop.getDesktop().browse(reportFile.toURI());
	            }

	        } catch (Exception e) {
	            System.out.println("Unable to auto-open Extent Report");
	            e.printStackTrace();
	        }
	    }
	
	
	
	

}
