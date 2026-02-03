package core.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages Extent Reports configuration and lifecycle.
 * Provides thread-safe test instance management for parallel execution.
 */
public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    private static final Map<String, ExtentTest> testMap = new HashMap<>();
    private static String reportPath;

    private ExtentReportManager() {
        // Private constructor to prevent instantiation
    }

    /**
     * Initializes the Extent Reports with Spark Reporter.
     * Creates a new report file with timestamp.
     */
    public static synchronized ExtentReports initReports() {
        if (extentReports == null) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            reportPath = System.getProperty("user.dir") + "/test-output/ExtentReports/";
            
            // Create reports directory if it doesn't exist
            File reportsDir = new File(reportPath);
            if (!reportsDir.exists()) {
                reportsDir.mkdirs();
            }

            String reportFile = reportPath + "ExtentReport.html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFile);
            configureSparkReporter(sparkReporter);

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            setSystemInfo();
        }
        return extentReports;
    }

    /**
     * Configures the Spark Reporter with custom settings.
     */
    private static void configureSparkReporter(ExtentSparkReporter sparkReporter) {
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setDocumentTitle("Playwright Test Automation Report");
        sparkReporter.config().setReportName("Test Execution Report");
        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");
        sparkReporter.config().setEncoding("UTF-8");
        sparkReporter.config().setCss(".badge-primary { background-color: #1976d2; }");
    }

    /**
     * Sets system information in the report.
     */
    private static void setSystemInfo() {
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("OS Version", System.getProperty("os.version"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));
        extentReports.setSystemInfo("Browser", System.getProperty("browser", "chromium"));
        extentReports.setSystemInfo("Environment", System.getProperty("env", "QA"));
    }

    /**
     * Creates a new test instance in the report.
     * @param testName Name of the test
     * @param description Description of the test
     * @return ExtentTest instance
     */
    public static synchronized ExtentTest createTest(String testName, String description) {
        ExtentTest test = initReports().createTest(testName, description);
        extentTest.set(test);
        testMap.put(testName, test);
        return test;
    }

    /**
     * Creates a new test instance with just the name.
     * @param testName Name of the test
     * @return ExtentTest instance
     */
    public static synchronized ExtentTest createTest(String testName) {
        return createTest(testName, "");
    }

    /**
     * Gets the current thread's test instance.
     * @return Current ExtentTest instance
     */
    public static ExtentTest getTest() {
        return extentTest.get();
    }

    /**
     * Gets a test instance by name.
     * @param testName Name of the test
     * @return ExtentTest instance or null if not found
     */
    public static ExtentTest getTest(String testName) {
        return testMap.get(testName);
    }

    /**
     * Removes the current thread's test instance.
     */
    public static void removeTest() {
        extentTest.remove();
    }

    /**
     * Flushes the report to write all pending data.
     * Should be called at the end of test execution.
     */
    public static synchronized void flushReports() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    /**
     * Gets the report path.
     * @return Path to the report directory
     */
    public static String getReportPath() {
        return reportPath;
    }

    /**
     * Resets the ExtentReports instance.
     * Useful for reinitializing reports.
     */
    public static synchronized void resetReports() {
        if (extentReports != null) {
            extentReports.flush();
            extentReports = null;
        }
        testMap.clear();
    }
}
