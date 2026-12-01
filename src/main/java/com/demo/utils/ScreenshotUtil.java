package com.demo.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {

    private static final Logger log =
            LogManager.getLogger(ScreenshotUtil.class);

    private ScreenshotUtil() {
        // Prevent object creation
    }

    /**
     * Saves a PNG screenshot in the screenshots folder.
     *
     * @return screenshot file path, or null if capture fails
     */
    public static String saveToFile(WebDriver driver, String testName) {

        if (driver == null) {
            log.warn("Cannot save screenshot because WebDriver is null");
            return null;
        }

        try {

            File source =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

            Path folder = Paths.get("screenshots");

            Files.createDirectories(folder);

            String time = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss_SSS"
            ).format(new Date());

            String safeTestName = testName.replaceAll(
                    "[^a-zA-Z0-9._-]",
                    "_"
            );

            Path target = folder.resolve(
                    safeTestName + "_" + time + ".png"
            );

            Files.copy(
                    source.toPath(),
                    target,
                    StandardCopyOption.REPLACE_EXISTING
            );

            log.info("Screenshot saved successfully: {}", target);

            return target.toString();

        } catch (Exception e) {

            log.error("Failed to save screenshot for test: {}", testName, e);

            return null;
        }
    }

    /**
     * Captures a screenshot and returns it as a Base64 string.
     * Used by ExtentReports and Allure attachments.
     *
     * @return Base64 screenshot, or null if capture fails
     */
    public static String asBase64(WebDriver driver) {

        if (driver == null) {
            log.warn("Cannot capture Base64 screenshot because WebDriver is null");
            return null;
        }

        try {

            return ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);

        } catch (Exception e) {

            log.error("Failed to capture Base64 screenshot", e);

            return null;
        }
    }
}