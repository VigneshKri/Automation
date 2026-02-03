package core.reports;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

/**
 * TestNG listener for Extent Reports integration.
 * Automatically logs test results and captures screenshots on failure.
 */
public class ExtentTestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("============================================");
        System.out.println("Test Suite Started: " + context.getName());
        System.out.println("============================================");
        ExtentReportManager.initReports();
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("============================================");
        System.out.println("Test Suite Finished: " + context.getName());
        System.out.println("Total Tests: " + context.getAllTestMethods().length);
        System.out.println("Passed: " + context.getPassedTests().size());
        System.out.println("Failed: " + context.getFailedTests().size());
        System.out.println("Skipped: " + context.getSkippedTests().size());
        System.out.println("============================================");
        ExtentReportManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        
        if (description == null || description.isEmpty()) {
            description = "Test: " + testName;
        }

        ExtentTest test = ExtentReportManager.createTest(testName, description);
        
        // Add test categories/groups
        String[] groups = result.getMethod().getGroups();
        if (groups.length > 0) {
            test.assignCategory(groups);
        }

        // Add test parameters if any
        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            test.info("Test Parameters: " + Arrays.toString(parameters));
        }

        System.out.println(">>> Starting Test: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        long duration = result.getEndMillis() - result.getStartMillis();

        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.PASS, MarkupHelper.createLabel(
                    "TEST PASSED: " + testName, ExtentColor.GREEN));
            test.info("Execution Time: " + duration + " ms");
        }

        System.out.println("<<< Test PASSED: " + testName + " (Duration: " + duration + "ms)");
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        long duration = result.getEndMillis() - result.getStartMillis();

        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.FAIL, MarkupHelper.createLabel(
                    "TEST FAILED: " + testName, ExtentColor.RED));
            
            if (throwable != null) {
                test.fail(throwable);
                test.fail("Failure Reason: " + throwable.getMessage());
            }

            test.info("Execution Time: " + duration + " ms");

            // Try to capture screenshot on failure
            try {
                String screenshotPath = captureScreenshot(testName);
                if (screenshotPath != null) {
                    test.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
                }
            } catch (Exception e) {
                test.warning("Could not capture screenshot: " + e.getMessage());
            }
        }

        System.out.println("<<< Test FAILED: " + testName);
        if (throwable != null) {
            System.out.println("    Reason: " + throwable.getMessage());
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();

        ExtentTest test = ExtentReportManager.createTest(testName);
        test.log(Status.SKIP, MarkupHelper.createLabel(
                "TEST SKIPPED: " + testName, ExtentColor.ORANGE));

        if (throwable != null) {
            test.skip(throwable);
        }

        // Check for dependency failures
        String[] dependentMethods = result.getMethod().getMethodsDependedUpon();
        if (dependentMethods.length > 0) {
            test.info("Skipped due to dependency on: " + Arrays.toString(dependentMethods));
        }

        System.out.println("<<< Test SKIPPED: " + testName);
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.WARNING, MarkupHelper.createLabel(
                    "TEST FAILED WITHIN SUCCESS PERCENTAGE: " + testName, ExtentColor.AMBER));
        }

        System.out.println("<<< Test Failed but within success percentage: " + testName);
        ExtentReportManager.removeTest();
    }

    /**
     * Captures a screenshot for the test.
     * Override this method in your test class to provide actual screenshot capture.
     * @param testName Name of the test
     * @return Path to the screenshot file or null
     */
    private String captureScreenshot(String testName) {
        // This is a placeholder - actual implementation should use Playwright's screenshot capability
        // The BaseTest class can override this to provide actual screenshot capture
        return null;
    }
}
