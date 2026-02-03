package core.reports;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

/**
 * Utility class for logging messages to Extent Reports.
 * Provides convenient methods for different log levels and formats.
 */
public class ExtentLogger {

    private ExtentLogger() {
        // Private constructor to prevent instantiation
    }

    /**
     * Logs an info message.
     * @param message Message to log
     */
    public static void info(String message) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(message);
        }
        System.out.println("[INFO] " + message);
    }

    /**
     * Logs a pass message with green label.
     * @param message Message to log
     */
    public static void pass(String message) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.pass(MarkupHelper.createLabel(message, ExtentColor.GREEN));
        }
        System.out.println("[PASS] " + message);
    }

    /**
     * Logs a fail message with red label.
     * @param message Message to log
     */
    public static void fail(String message) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.fail(MarkupHelper.createLabel(message, ExtentColor.RED));
        }
        System.out.println("[FAIL] " + message);
    }

    /**
     * Logs a fail message with exception.
     * @param message Message to log
     * @param throwable Exception to log
     */
    public static void fail(String message, Throwable throwable) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.fail(MarkupHelper.createLabel(message, ExtentColor.RED));
            test.fail(throwable);
        }
        System.out.println("[FAIL] " + message);
        if (throwable != null) {
            throwable.printStackTrace();
        }
    }

    /**
     * Logs a skip message with orange label.
     * @param message Message to log
     */
    public static void skip(String message) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.skip(MarkupHelper.createLabel(message, ExtentColor.ORANGE));
        }
        System.out.println("[SKIP] " + message);
    }

    /**
     * Logs a warning message with amber label.
     * @param message Message to log
     */
    public static void warning(String message) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.warning(MarkupHelper.createLabel(message, ExtentColor.AMBER));
        }
        System.out.println("[WARNING] " + message);
    }

    /**
     * Logs a step action.
     * @param stepDescription Description of the step
     */
    public static void step(String stepDescription) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info("<b>Step:</b> " + stepDescription);
        }
        System.out.println("[STEP] " + stepDescription);
    }

    /**
     * Logs a screenshot with a message.
     * @param message Message to log
     * @param screenshotPath Path to the screenshot file
     */
    public static void screenshot(String message, String screenshotPath) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            try {
                test.info(message, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                test.warning("Could not attach screenshot: " + e.getMessage());
            }
        }
        System.out.println("[SCREENSHOT] " + message + " - " + screenshotPath);
    }

    /**
     * Logs a Base64 encoded screenshot.
     * @param message Message to log
     * @param base64Screenshot Base64 encoded screenshot string
     */
    public static void screenshotBase64(String message, String base64Screenshot) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            try {
                test.info(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            } catch (Exception e) {
                test.warning("Could not attach screenshot: " + e.getMessage());
            }
        }
        System.out.println("[SCREENSHOT] " + message);
    }

    /**
     * Logs JSON content in formatted view.
     * @param message Message to log
     * @param json JSON string to display
     */
    public static void json(String message, String json) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(message);
            test.info(MarkupHelper.createCodeBlock(json, CodeLanguage.JSON));
        }
        System.out.println("[JSON] " + message + "\n" + json);
    }

    /**
     * Logs XML content in formatted view.
     * @param message Message to log
     * @param xml XML string to display
     */
    public static void xml(String message, String xml) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(message);
            test.info(MarkupHelper.createCodeBlock(xml, CodeLanguage.XML));
        }
        System.out.println("[XML] " + message + "\n" + xml);
    }

    /**
     * Logs a code block.
     * @param message Message to log
     * @param code Code to display
     * @param language Programming language
     */
    public static void code(String message, String code, CodeLanguage language) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(message);
            test.info(MarkupHelper.createCodeBlock(code, language));
        }
        System.out.println("[CODE] " + message + "\n" + code);
    }

    /**
     * Logs a table with data.
     * @param message Message to log
     * @param data 2D array of table data
     */
    public static void table(String message, String[][] data) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(message);
            test.info(MarkupHelper.createTable(data));
        }
        System.out.println("[TABLE] " + message);
    }

    /**
     * Logs a label with custom color.
     * @param message Message to log
     * @param color Label color
     */
    public static void label(String message, ExtentColor color) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.info(MarkupHelper.createLabel(message, color));
        }
        System.out.println("[LABEL] " + message);
    }

    /**
     * Creates a child node in the current test.
     * @param nodeName Name of the child node
     * @return ExtentTest node instance
     */
    public static ExtentTest createNode(String nodeName) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            return test.createNode(nodeName);
        }
        return null;
    }

    /**
     * Creates a child node with description.
     * @param nodeName Name of the child node
     * @param description Description of the node
     * @return ExtentTest node instance
     */
    public static ExtentTest createNode(String nodeName, String description) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            return test.createNode(nodeName, description);
        }
        return null;
    }

    /**
     * Assigns a category to the current test.
     * @param categories Categories to assign
     */
    public static void assignCategory(String... categories) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.assignCategory(categories);
        }
    }

    /**
     * Assigns an author to the current test.
     * @param authors Authors to assign
     */
    public static void assignAuthor(String... authors) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.assignAuthor(authors);
        }
    }

    /**
     * Assigns a device to the current test.
     * @param devices Devices to assign
     */
    public static void assignDevice(String... devices) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.assignDevice(devices);
        }
    }
}
