package com.demo.listeners;

import java.io.ByteArrayInputStream;
import java.util.Base64;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.demo.driver.DriverManager;
import com.demo.utils.ExtentManager;
import com.demo.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import java.util.Base64;
/**
 * Handles TestNG test events.
 *
 * Reports results to:
 * 1. ExtentReports
 * 2. Allure Reports
 * 3. Log4j console/file logs
 *
 * Captures screenshots when tests fail or are skipped.
 */
public class TestListener implements ITestListener {

    private static final Logger log =
            LogManager.getLogger(TestListener.class);

    private static final ExtentReports extent =
            ExtentManager.getInstance();

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        String name = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        log.info("START : {}", name);

        ExtentTest extentTest =
                (description == null || description.isEmpty())
                        ? extent.createTest(name)
                        : extent.createTest(name, description);

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String name = result.getMethod().getMethodName();

        log.info("PASS  : {}", name);

        ExtentTest extentTest = test.get();

        if (extentTest != null) {
            extentTest.pass("Test passed");
        }

        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String name = result.getMethod().getMethodName();

        log.error("FAIL  : {} -> {}", name, result.getThrowable());

        WebDriver driver = DriverManager.getDriver();

        ExtentTest extentTest = test.get();

        try {

            // Save screenshot to the existing screenshots location
            String savedFile = ScreenshotUtil.saveToFile(driver, name);

            if (savedFile != null) {
                log.info("Screenshot saved: {}", savedFile);
            }

            // Capture screenshot once and use it for both reports
            String screenshot = ScreenshotUtil.asBase64(driver);

            if (screenshot != null && !screenshot.isEmpty()) {

                // Attach screenshot to ExtentReports
                if (extentTest != null) {
                    extentTest.fail(
                            "Test failed",
                            MediaEntityBuilder
                                    .createScreenCaptureFromBase64String(screenshot)
                                    .build()
                    );
                }

                // Attach screenshot to Allure
                attachScreenshotToAllure(
                        "Failure screenshot",
                        screenshot
                );
            }

        } catch (Exception e) {
            log.error("Unable to capture or attach failure screenshot", e);
        }

        // ExtentReports failure details
        if (extentTest != null && result.getThrowable() != null) {
            extentTest.fail(result.getThrowable());
        }

        // Allure TestNG adapter automatically records the test failure
        test.remove();
    }

    /**
     * TestNG can report a failed attempt as skipped when retrying.
     */
    @Override
    public void onTestSkipped(ITestResult result) {

        String name = result.getMethod().getMethodName();

        log.warn(
                "SKIP  : {} (a failed attempt that will be retried, or a skipped test)",
                name
        );

        WebDriver driver = DriverManager.getDriver();

        ExtentTest extentTest = test.get();

        try {

            String screenshot = ScreenshotUtil.asBase64(driver);

            if (screenshot != null && !screenshot.isEmpty()) {

                // Attach screenshot to ExtentReports
                if (extentTest != null) {
                    extentTest.skip(
                            "Test skipped or attempt failed",
                            MediaEntityBuilder
                                    .createScreenCaptureFromBase64String(screenshot)
                                    .build()
                    );
                }

                // Attach screenshot to Allure
                attachScreenshotToAllure(
                        "Skipped test screenshot",
                        screenshot
                );
            }

        } catch (Exception e) {
            log.error("Unable to capture skipped test screenshot", e);
        }

        if (extentTest != null && result.getThrowable() != null) {
            extentTest.skip(result.getThrowable());
        }

        test.remove();
    }

    /**
     * Attaches a Base64 screenshot to the Allure report.
     */
    private void attachScreenshotToAllure(
            String attachmentName,
            String base64Screenshot) {

        try {
            byte[] imageBytes = Base64.getDecoder().decode(base64Screenshot);

            Allure.attachment(
                    attachmentName,
                    new ByteArrayInputStream(imageBytes)
            );

            log.info("Screenshot attached to Allure: {}", attachmentName);

        } catch (Exception e) {
            log.error("Unable to attach screenshot to Allure", e);
        }
    }
    @Override
    public void onFinish(ITestContext context) {

        log.info("Test execution completed: {}", context.getName());

        extent.flush();

        log.info("ExtentReports report generated successfully");
    }
}