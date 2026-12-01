package com.demo.driver;

import org.openqa.selenium.WebDriver;

/**
 * Maintains a separate WebDriver instance for each test thread.
 * Supports parallel TestNG execution.
 */
public final class DriverManagerDup {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManagerDup() {
        // Prevent object creation
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static void quitDriver() {

        WebDriver driver = DRIVER.get();

        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            DRIVER.remove();
        }
    }
}