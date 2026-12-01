package com.demo.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.demo.config.ConfigReader;

/**
 * Every kind of wait, shown on SauceDemo.
 * BasePage already gives us "wait", a WebDriverWait with the explicit timeout from config.properties.
 */
public class SauceWaitsPageDup extends BasePageDup {

    public SauceWaitsPageDup(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private static final String URL = ConfigReader.get("saucedemo.url");

    private final By usernameField  = By.id("user-name");
    private final By passwordField  = By.id("password");
    private final By loginButton    = By.id("login-button");
    private final By errorMessage   = By.cssSelector("[data-test='error']");
    private final By heading        = By.className("title");
    private final By productName    = By.className("inventory_item_name");
    private final By productItem    = By.className("inventory_item");
    private final By cartBadge      = By.className("shopping_cart_badge");
    private final By addBackpack    = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By addBikeLight   = By.id("add-to-cart-sauce-labs-bike-light");
    private final By menuButton     = By.id("react-burger-menu-btn");
    private final By logoutLink     = By.id("logout_sidebar_link");

   

    public SauceWaitsPageDup open() {
        driver.get(URL);
        return this;
    }

    private void enterCredentialsAndSubmit(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    // =====================================================================================
    // 1. IMPLICIT WAIT: one setting for the whole driver. Every findElement waits up to
    //    this long before giving up. (BaseTest sets it from config.properties.)
    // =====================================================================================
    public SauceWaitsPageDup setImplicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        return this;
    }

    public SauceWaitsPageDup resetImplicitWait() {
        return setImplicitWait(ConfigReader.getInt("implicit.wait.seconds"));
    }

    /** Looks for an element that does not exist and returns how long the search took. */
    public long measureLookupOfMissingElementMillis() {
        long start = System.currentTimeMillis();
        driver.findElements(By.id("this-element-does-not-exist"));
        return System.currentTimeMillis() - start;
    }

    // =====================================================================================
    // 2. EXPLICIT WAIT (WebDriverWait + ExpectedConditions): wait for ONE specific condition
    // =====================================================================================

    /** elementToBeClickable */
    public boolean waitForLoginButtonToBeClickable() {
        return wait.until(ExpectedConditions.elementToBeClickable(loginButton)).isEnabled();
    }

    /** titleIs */
    public boolean waitForTitleToBe(String title) {
        return wait.until(ExpectedConditions.titleIs(title));
    }

    /** titleContains */
    public boolean waitForTitleToContain(String part) {
        return wait.until(ExpectedConditions.titleContains(part));
    }

    /** attributeToBe */
    public boolean waitForPasswordFieldTypeToBe(String type) {
        return wait.until(ExpectedConditions.attributeToBe(passwordField, "type", type));
    }

    /** urlContains: log in, then wait until the address bar changes. */
    public String loginAndWaitForUrlToContain(String username, String password, String part) {
        enterCredentialsAndSubmit(username, password);
        wait.until(ExpectedConditions.urlContains(part));
        return driver.getCurrentUrl();
    }

    /** visibilityOfElementLocated: wrong login, then wait for the red error to appear. */
    public String failedLoginAndWaitForErrorToBeVisible(String username, String password) {
        enterCredentialsAndSubmit(username, password);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    /** ExpectedConditions.or: continue when EITHER the products page OR an error shows up. */
    public boolean loginAndWaitForAnyOutcome(String username, String password) {
        enterCredentialsAndSubmit(username, password);
        return wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("inventory"),
                ExpectedConditions.visibilityOfElementLocated(errorMessage)));
    }

    /** textToBePresentInElementLocated */
    public boolean waitForHeadingToContain(String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(heading, text));
    }

    /** visibilityOfAllElementsLocatedBy: waits for ALL matches, returns the list. */
    public int waitForAllProductNamesToBeVisible() {
        List<WebElement> names = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productName));
        return names.size();
    }

    /** numberOfElementsToBe */
    public int waitForProductCountToBe(int expected) {
        List<WebElement> items = wait.until(ExpectedConditions.numberOfElementsToBe(productItem, expected));
        return items.size();
    }

    /** presenceOfElementLocated + textToBe: add a product, wait for the cart badge to show "1". */
    public String addBackpackAndWaitForBadge() {
        driver.findElement(addBackpack).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(cartBadge));
        wait.until(ExpectedConditions.textToBe(cartBadge, "1"));
        return driver.findElement(cartBadge).getText();
    }

    /** invisibilityOfElementLocated: remove the product, wait for the badge to go away. */
    public boolean removeBackpackAndWaitForBadgeToDisappear() {
        driver.findElement(removeBackpack).click();
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(cartBadge));
    }

    /** stalenessOf: an old element becomes "stale" when its page is replaced. */
    public boolean logoutAndWaitForOldPageToDisappear() {
        WebElement oldHeading = driver.findElement(heading);   // exists only on the products page
        click(menuButton);
        click(logoutLink);
        return wait.until(ExpectedConditions.stalenessOf(oldHeading));
    }

    // =====================================================================================
    // 3. EXPLICIT WAIT WITH YOUR OWN CONDITION (a lambda), when no ExpectedConditions fits
    // =====================================================================================
    public SauceWaitsPageDup addBackpackAndBikeLight() {
        driver.findElement(addBackpack).click();
        driver.findElement(addBikeLight).click();
        return this;
    }

    /** Waits until the number on the cart badge equals the expected number. */
    public boolean waitForBadgeNumber(int expected) {
        return wait.until(d -> {
            List<WebElement> badge = d.findElements(cartBadge);
            int shown = badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
            return shown == expected;
        });
    }

    // =====================================================================================
    // 4. FLUENT WAIT: you choose the timeout, how often it checks, and which errors to ignore
    // =====================================================================================
    public String fluentWaitForBadgeText() {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))                  // give up after 15 seconds
                .pollingEvery(Duration.ofMillis(500))                 // check twice a second
                .ignoring(NoSuchElementException.class)               // keep trying if not found yet
                .ignoring(StaleElementReferenceException.class)       // keep trying if the page re-drew
                .withMessage("The cart badge did not appear");        // shown if it times out

        WebElement badge = fluentWait.until(d -> d.findElement(cartBadge));
        return badge.getText();
    }

    // =====================================================================================
    // 5. PAGE LOAD AND SCRIPT TIMEOUTS, and waiting for the browser's own "ready" flag
    // =====================================================================================
    public SauceWaitsPageDup setPageLoadTimeout(int seconds) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(seconds));   // max time for driver.get()
        return this;
    }

    public SauceWaitsPageDup setScriptTimeout(int seconds) {
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(seconds));     // max time for executeAsyncScript
        return this;
    }

    /** Waits until the browser says the page has finished loading. */
    public boolean waitForPageToBeFullyLoaded() {
        return wait.until(d -> "complete".equals(((JavascriptExecutor) d).executeScript("return document.readyState")));
    }

    // =====================================================================================
    // 6. HARD SLEEP: waits the FULL time, every time. Avoid it in real tests.
    // =====================================================================================
    public SauceWaitsPageDup hardSleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return this;
    }
}