package com.demo.base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.demo.config.ConfigReader;
import com.demo.driver.DriverFactory;
import com.demo.driver.DriverManager;

/** Every test class extends this: it starts a browser before each test and closes it after. */
public class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);
//this method is responsible for getting the driver the DriverManager class
    public static WebDriver getDriver() {
        return DriverManager.getDriver();
    }
//it should always execute before every @test method
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser");
        log.info("Starting {} browser", browser);

        WebDriver driver = DriverFactory.createDriver(browser);
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait.seconds")));
        DriverManager.setDriver(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        log.info("Closing browser");
        DriverManager.quitDriver();
    }
}