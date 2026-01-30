package com.base;

import java.awt.AWTException;
import java.awt.Desktop;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();
    private static ExtentReports extentReports;
    private static File reportFile;
    private static Robot robot;

    // ---------- WebDriver Getters/Setters ----------
    public static WebDriver getDriver() { return tlDriver.get(); }
    public static void setDriver(WebDriver driver) { tlDriver.set(driver); }
    public static ExtentTest getTest() { return tlTest.get(); }
    public static void setTest(ExtentTest test) { tlTest.set(test); }

    // ---------- Browser Launch ----------
    public static void launchBrowser(String browserName) {
        try {
            switch (browserName.toLowerCase()) {
                case "chrome" -> {
                    WebDriverManager.chromedriver().setup();
                    setDriver(new ChromeDriver());
                }
                case "firefox" -> {
                    WebDriverManager.firefoxdriver().setup();
                    setDriver(new FirefoxDriver());
                }
                case "edge" -> {
                    WebDriverManager.edgedriver().setup();
                    setDriver(new EdgeDriver());
                }
                default -> Assert.fail("Unsupported browser: " + browserName);
            }
            getDriver().manage().window().maximize();
            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println(browserName + " launched successfully.");
        } catch (Exception e) {
            Assert.fail("Browser launch failed: " + e.getMessage());
        }
    }

    public static void launchUrl(String url) {
        try { getDriver().get(url); }
        catch (Exception e) { Assert.fail("Unable to navigate to URL: " + url); }
    }

    public static void terminateBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
            tlDriver.remove();
        }
    }

    // ---------- Waits ----------
    public static void implicitWait(int seconds) {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public static void waitForVisibility(WebElement element, int seconds) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(seconds))
            .until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForClickable(WebElement element, int seconds) {
        new WebDriverWait(getDriver(), Duration.ofSeconds(seconds))
            .until(ExpectedConditions.elementToBeClickable(element));
    }

    // ---------- Actions ----------
    public static void click(WebElement element) {
        try {
            waitForClickable(element, 10);
            scrollIntoView(element);
            element.click();
        } catch (Exception e) {
            Assert.fail("Click failed: " + e.getMessage());
        }
    }

    public static void clickJS(WebElement element) {
        try {
            scrollIntoView(element);
            ((JavascriptExecutor)getDriver()).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            Assert.fail("JS click failed: " + e.getMessage());
        }
    }

    public static void sendKeys(WebElement element, String text) {
        try {
            waitForVisibility(element, 10);
            scrollIntoView(element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            Assert.fail("sendKeys failed: " + e.getMessage());
        }
    }

    public static void clearField(WebElement element) {
        try {
            waitForVisibility(element, 10);
            scrollIntoView(element);
            element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            element.sendKeys(Keys.BACK_SPACE);
        } catch (Exception e) {
            Assert.fail("clearField failed: " + e.getMessage());
        }
    }

    public static void scrollIntoView(WebElement element) {
        ((JavascriptExecutor)getDriver()).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    // ---------- Dropdown Utilities ----------
    public static void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public static void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public static void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    public static List<String> getAllDropdownOptions(WebElement element) {
        List<String> optionsText = new ArrayList<>();
        for (WebElement option : new Select(element).getOptions()) {
            optionsText.add(option.getText().trim());
        }
        return optionsText;
    }

    // ---------- Robot Utilities ----------
    static {
        try { robot = new Robot(); }
        catch (AWTException e) { throw new RuntimeException("Failed to initialize Robot class"); }
    }

    public static void pressKey(int key) { robot.keyPress(key); robot.keyRelease(key); }
    public static void pressCtrlKey(int key) { robot.keyPress(KeyEvent.VK_CONTROL); robot.keyPress(key); robot.keyRelease(key); robot.keyRelease(KeyEvent.VK_CONTROL); }
    public static void pressAltKey(int key) { robot.keyPress(KeyEvent.VK_ALT); robot.keyPress(key); robot.keyRelease(key); robot.keyRelease(KeyEvent.VK_ALT); }
    public static void pressShiftKey(int key) { robot.keyPress(KeyEvent.VK_SHIFT); robot.keyPress(key); robot.keyRelease(key); robot.keyRelease(KeyEvent.VK_SHIFT); }

    public static void uploadFile(String filePath) {
        StringSelection selection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        robot.delay(500);
        pressCtrlKey(KeyEvent.VK_V);
        robot.delay(500);
        pressKey(KeyEvent.VK_ENTER);
    }

    // ---------- Screenshot ----------
    public static String takeScreenshot(String name) {
        String path = System.getProperty("user.dir") + "/Screenshots/" + name + "_" + new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date()) + ".png";
        try {
            File src = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
        return path;
    }

    // ---------- Extent Reports ----------
    public static void startExtentReport(String location) {
        String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
        reportFile = new File(location + "Automation_Report_" + timestamp + ".html");
        ExtentSparkReporter spark = new ExtentSparkReporter(reportFile);
        extentReports = new ExtentReports();
        extentReports.attachReporter(spark);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("Automation Test Report");
    }

    public static void flushExtentReport() {
        try {
            extentReports.flush();
            Desktop.getDesktop().browse(reportFile.toURI());
        } catch (Exception e) { e.printStackTrace(); }
    }
}