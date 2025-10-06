package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Utility class for creating and managing Extent HTML reports on a
 * per-test-case basis.
 */
public final class ExtentReportsGenerator {

    private ExtentReportsGenerator() { /* static helper – do not instantiate */ }

    /* --------------------------------------------------------------------- */
    /*  Report-creation helpers                                              */
    /* --------------------------------------------------------------------- */

    public static ExtentReports createReport(String testName) {

        String reportFile =
                "extent-reports/" + testName + "_" + DateUtil.getCurrentTime() + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportFile);
        spark.config().setReportName("Execution Report – " + testName);

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Executor", System.getProperty("user.name"));

        return extent;
    }

    public static ExtentTest createTest(ExtentReports extent,
                                        String testName,
                                        String description) {
        return extent.createTest(testName, description);
    }

    /* --------------------------------------------------------------------- */
    /*  Result logging                                                       */
    /* --------------------------------------------------------------------- */

    public static void addResult(ExtentTest test,
                                 String type,
                                 String stepDescription,
                                 WebDriver driver) {

        String resultType = type.toUpperCase();

        switch (resultType) {
            case "PASS":
                test.pass(stepDescription,
                          MediaEntityBuilder
                                  .createScreenCaptureFromPath(captureScreenshot(driver))
                                  .build());
                break;

            case "FAIL":
                test.fail(stepDescription,
                          MediaEntityBuilder
                                  .createScreenCaptureFromPath(captureScreenshot(driver))
                                  .build());
                break;

            case "INFO":
                test.info(stepDescription);
                break;

            default:
                test.warning("Unrecognised result type: " + type
                             + " for step: " + stepDescription);
        }
    }

    /* --------------------------------------------------------------------- */
    /*  Screenshot helper                                                    */
    /* --------------------------------------------------------------------- */

    /**
     * Captures a screenshot and returns the relative path written to disk so
     * that Extent can embed it.
     */
    private static String captureScreenshot(WebDriver driver) {

        // Take screenshot to a temporary file
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Guarantee screenshots folder exists
        Path screenshotsDir = Paths.get("extent-reports", "screenshots");
        try {
            Files.createDirectories(screenshotsDir);
        } catch (IOException ignored) { }

        // Build destination path (<ts>.png)
        String fileName   = "Step_" + System.currentTimeMillis() + ".png";
        Path   dest       = screenshotsDir.resolve(fileName);
        File   destinationFile = dest.toFile();

        try {
            FileUtils.copyFile(src, destinationFile);
        } catch (IOException e) {
            System.err.println("Screenshot capture failed: " + e.getMessage());
        }

        return dest.toString();
    }
}