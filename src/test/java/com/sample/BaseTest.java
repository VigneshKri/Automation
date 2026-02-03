package com.sample;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import core.BaseFramework;
import core.reports.ExtentLogger;
import core.reports.ExtentReportManager;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

public class BaseTest extends BaseFramework {
    
    private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + "/test-output/screenshots/";

    @BeforeSuite
    public void beforeSuite() {
        // Create screenshots directory
        new File(SCREENSHOT_DIR).mkdirs();
        
        Playwright playwright = Playwright.create();
        setPlaywright(playwright);
        System.out.println("Playwright initialized.");
    }

    @BeforeTest
    @Parameters({"browser", "headless"})
    public void beforeTest(@Optional("chromium") String browser, @Optional("true") String headless) {
        boolean isHeadless = Boolean.parseBoolean(headless);
        
        BrowserType browserType = switch (browser.toLowerCase()) {
            case "firefox" -> getPlaywright().firefox();
            case "webkit" -> getPlaywright().webkit();
            default -> getPlaywright().chromium();
        };
        
        setPageObject(browserType.launch(
                new BrowserType.LaunchOptions().setHeadless(isHeadless)
        ).newPage());
        
        System.out.println("Browser launched: " + browser + " (Headless: " + isHeadless + ")");
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {
        // Capture screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            captureScreenshot(result.getMethod().getMethodName());
        }
    }

    @AfterTest
    public void afterTest() {
        if (getPageObject() != null) {
            getPageObject().close();
        }
        System.out.println("Test execution completed.");
        System.out.println("Browser closed.");
    }

    @AfterSuite
    public void afterSuite() {
        if (getPlaywright() != null) {
            getPlaywright().close();
        }
        ExtentReportManager.flushReports();
        System.out.println("Playwright resources cleaned up.");
        System.out.println("Extent Reports generated at: " + ExtentReportManager.getReportPath());
    }

    /**
     * Captures a screenshot and attaches it to the Extent Report.
     * @param testName Name of the test for the screenshot file
     */
    protected void captureScreenshot(String testName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String screenshotName = testName + "_" + timestamp + ".png";
            String screenshotPath = SCREENSHOT_DIR + screenshotName;
            
            // Capture screenshot using Playwright
            getPageObject().screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath))
                    .setFullPage(true));
            
            // Attach to Extent Report
            ExtentLogger.screenshot("Screenshot on failure", screenshotPath);
            
            System.out.println("Screenshot captured: " + screenshotPath);
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }

    /**
     * Captures a screenshot and returns it as Base64 string.
     * @param testName Name of the test
     * @return Base64 encoded screenshot
     */
    protected String captureScreenshotAsBase64(String testName) {
        try {
            byte[] screenshotBytes = getPageObject().screenshot(
                    new com.microsoft.playwright.Page.ScreenshotOptions().setFullPage(true));
            String base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);
            ExtentLogger.screenshotBase64("Screenshot: " + testName, base64Screenshot);
            return base64Screenshot;
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}