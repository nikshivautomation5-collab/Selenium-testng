package com.demo.tests;

import com.demo.config.ConfigReader;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
//import com.demo.pages.InventoryPage;
import com.demo.pages.SauceLoginPageDup;

/**
 * Login feature of https://www.saucedemo.com in Page Object style.
 * (The invalid-login cases are in LoginDataDrivenTest.)
 * This class holds ONLY test steps and assertions.
 * Locators and Selenium commands live in the classes under com.demo.pages.
 *
 * Browser commands used (they are wrapped in BasePage):
 *   open()          -> driver.get(url)
 *   getBrowserTitle -> driver.getTitle()
 *   getCurrentUrl   -> driver.getCurrentUrl()
 *   getPageSource   -> driver.getPageSource()
 *   goBack/goForward/refreshPage -> driver.navigate().back()/forward()/refresh()
 *   maximizeWindow  -> driver.manage().window().maximize()
 */
public class SauceLoginTestDup extends BaseTest {

    private static final String LOGIN_URL     = ConfigReader.get("saucedemo.url");
    private static final String INVENTORY_URL = ConfigReader.get("saucedemo.inventory.url");

    private static final String VALID_USER  = ConfigReader.get("saucedemo.username");
    private static final String PASSWORD    = ConfigReader.get("saucedemo.password");

    // 1. The complete happy path with many steps
    @Test(description = "Valid login, refresh, and logout in one flow", enabled=false)
    public void validLoginAndLogoutFullFlow() {
    	SauceLoginPageDup logtest = new SauceLoginPageDup(getDriver());
    	logtest.open();
    	//String title  = logtest.getBrowserTitle();
    	System.out.println(logtest.getBrowserTitle());
    	Assert.assertEquals(logtest.getBrowserTitle(), "Swag Labs");
    	Assert.assertEquals(logtest.getCurrentUrl(),"https://www.saucedemo.com/");
    	Assert.assertTrue(logtest.getPageSource().contains("user-name"));
    }
    @Test(description = "Invalid login & checking the error msg using assertion", enabled=false)
    public void logintoDashboard() {
    	SauceLoginPageDup logtest = new SauceLoginPageDup(getDriver());
    	logtest.open();
    	logtest.enterCredentialsAndSubmit("Nikhila", "Testuser123");
    	Assert.assertTrue(logtest.getErrorMessage().contains("Username and password do not match"),"username and password is matching");
    	Assert.assertEquals(logtest.getErrorMessage(), "Username and password do not match any user in this service" , "error message validation!!!!");
    	
    }
    
    @Test(description = "valid username , password and successful login")
    public void successfulLogin() {
    	SauceLoginPageDup logtest = new SauceLoginPageDup(getDriver());
    	logtest.open();
    	logtest.enterCredentialsAndSubmit("standard_user", "secret_sauce");
    	
    }
}
   
