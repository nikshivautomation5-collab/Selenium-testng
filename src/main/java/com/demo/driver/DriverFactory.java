package com.demo.driver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.demo.config.ConfigReader;

/** Creates the browser chosen in config.properties (or with -Dbrowser=...). */
public final class DriverFactory {

    private DriverFactory() { //doubt
    }

    public static WebDriver createDriver(String browser) {
        boolean headless = ConfigReader.getBoolean("headless");
        PageLoadStrategy strategy = PageLoadStrategy.fromString(ConfigReader.get("page.load.strategy"));

        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver(chromeOptions(headless, strategy));
                break;
            case "firefox":
                driver = new FirefoxDriver(firefoxOptions(headless, strategy));
                break;
            case "edge":
                driver = new EdgeDriver(edgeOptions(headless, strategy));
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser
                        + ". Use chrome, firefox or edge.");
        }

        if (!headless) {
            driver.manage().window().maximize();
        }
        return driver;
    }

    // Switches off the "Save password?" and "Change your password" pop-ups
    private static Map<String, Object> passwordPrefs() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        return prefs;
    }

    private static ChromeOptions chromeOptions(boolean headless, PageLoadStrategy strategy) {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(strategy);
        options.setExperimentalOption("prefs", passwordPrefs());
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }

    private static EdgeOptions edgeOptions(boolean headless, PageLoadStrategy strategy) {
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(strategy);
        options.setExperimentalOption("prefs", passwordPrefs());
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        return options;
    }

    private static FirefoxOptions firefoxOptions(boolean headless, PageLoadStrategy strategy) {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(strategy);
        if (headless) {
            options.addArguments("-headless", "--width=1920", "--height=1080");
        }
        return options;
    }
}
