package com.base;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseClass {
	
	public static WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static File extentReportFile;
	
	public static void startReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/FrameworkDesignAutomation.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);	
	}
	
	
//-------------------Browser Launched ---------------------------
	public static WebDriver launchBrowser(String browserName,String url) {
		try {
			if(browserName.equalsIgnoreCase("Chrome")) {
				driver = new ChromeDriver();
			}else if(browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}else if(browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}else {
				Assert.fail("Invaild Browser Name");
			}	
			driver.manage().window().maximize();
			test = extent.createTest("Automation Framework is Started With Java Selenium");
			driver.get(url);
			test.info("Browser Launched and URL Open: "+url);
			test.pass("Browser Launched Successfully : "+browserName);
		}catch(Exception e) {
			Assert.fail("ERROR : OCCURS DURING BROWSER LAUNCH");
			test.fail("Failed Launch Browser : "+url);
		}
		return driver;
	}
	
// ------------------Basic Utils ---------------------
	
	public static void launchUrl(String url) {
		try {
			driver.get(url);
		}catch(Exception e) {
			Assert.fail("URL Launch Failed");
		}
	}
	
	public static String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
	
	public static String getTitle() {
		return driver.getTitle();
	}
	
// ----------------SendKeys ----------------------------
	
	public static void type(WebElement element,String text) {
		try {
			element.clear();
			element.sendKeys(text);
		}catch(Exception e) {
			Assert.fail("Unable to Type Value");
		}
	}
	
	public static void click(WebElement element) {
		try {
			element.click();
		}catch(Exception e) {
			Assert.fail("Unable to Click Element");
		}
	}
	
// ---------------------------Waits-------------------------------------
	
	public static void implicitWait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
	
	public static void explicitWaitVisible(WebElement element,int sec) {
		new WebDriverWait(driver,Duration.ofSeconds(sec))
			.until(ExpectedConditions.visibilityOf(element));
	}
	
	public static void explicitWaitClickable(WebElement element,int sec) {
		new WebDriverWait(driver,Duration.ofSeconds(sec))
			.until(ExpectedConditions.elementToBeClickable(element));
	}
	
// --------------------------Action------------------------------------
	
	
	public static void actionClick(WebElement element) {
		new Actions(driver).click(element).perform();
	}
	
	public static void hover(WebElement element) {
		new Actions(driver).moveToElement(element).perform();
	}
	
	public static void dragDrop(WebElement src,WebElement dest) {
		new Actions(driver).dragAndDrop(src, dest).perform();
	}

// -------------------------Alert-----------------------------------
	
	public static String alertGetText() {
		return driver.switchTo().alert().getText();
	}
	
	public static void  alertAccept() {
		driver.switchTo().alert().accept();
	}
	
	public static void alertDismiss() {
		driver.switchTo().alert().dismiss();
	}
	
	public static void alertSendKeys(String text) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
		alert.accept();
	}
	
//-------------------------Frames----------------------------------------
	
	public static void switchToFrameByIndex(int index) {
		driver.switchTo().frame(index);
	}
	
	public static void switchToFrameByElement(WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public static void switchToFrameDefault() {
		driver.switchTo().defaultContent();
	}
//----------------------Windows-----------------------------
	
	public static void switchToWindow(int index) {
		List<String> windows = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windows.get(index));
	}
	
//---------------------JavaScriptExecutor--------------------------
	
	public static void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
	}
	
	public static void jsSendkeys(WebElement element,String text) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value="+test+";",element);
	}
	
	public static void scrollDown(int pixels) {
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,"+pixels+")");
	}
	
	public static void scrollUp(int pixels) {
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,-"+pixels+")");
	}
	
//-----------------------Screenshots-------------------------------------
	
	public static String takeScreenshot(String name) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String filepath = System.getProperty("user.dir") + "/Screenshots/" + name + "_" + timestamp + ".png";
		
		try {
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File dest = new File(filepath);
			dest.getParentFile().mkdirs();
			FileUtils.copyFile(src, dest);
		}catch(Exception e) {
			System.out.println("Screenshot Failed");
		}
		return filepath;
	}
	
//------------------------Validation------------------------------
	public static void verifyEquals(String actual,String expected) {
		Assert.assertEquals(actual, expected);
	}
	
//-----------------------ExtentReportSetUp-------------------------------
	
	public static void startExtentReport(String location) {
		
		try {
			extent = new ExtentReports();
			extentReportFile = new File(location);
			
			ExtentSparkReporter spark = new ExtentSparkReporter(extentReportFile);
			extent.attachReporter(spark);
			
			extent.setSystemInfo("OS",System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void flushReport() {
		try {
			extent.flush();
			Desktop.getDesktop().browse(extentReportFile.toURI());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
//----------------------Quit Browser----------------------------------------
	
	public static void quitBrowser() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
