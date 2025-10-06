package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;


/**
 * Common base utilities for all test classes.
 */
public class baseClass {

    // Shared WebDriver instance
    protected static WebDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;

    /**
     * Initialise (or retrieve) a Chrome WebDriver.
     *
     *  • Sets-up the chromedriver binary with WebDriverManager
     *  • Launches Chrome maximised
     *  • Adds a sensible implicit-wait
     *
     * @return a live, ready-to-use WebDriver
     */
    public static WebDriver initChromeDriver() {

        if (driver == null) {
            // Download / set up the chromedriver binary automatically
            WebDriverManager.chromedriver().setup();

            // Optional browser settings
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--incognito");

            driver = new ChromeDriver(options);

            // Configure a default implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

        return driver;
    }
    /**
     * Launches the given URL in the browser.
     *
     * @param url the URL to open (passed from the test case)
     * @return the active WebDriver instance for chaining if required
     */
    public static WebDriver launchURL(String url) {
        // Ensure the driver is initialised
        if (driver == null) {
            initChromeDriver();
        }

        driver.get(url);
        return driver;
    }
    /**
     * Cleanly quit the driver and release resources.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}