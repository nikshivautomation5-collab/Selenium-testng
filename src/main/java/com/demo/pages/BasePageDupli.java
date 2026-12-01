package com.demo.pages;

import com.demo.config.ConfigReader;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Common actions shared by all page classes. */
public class BasePageDupli {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePageDupli(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
    }

    /** Opens a URL and removes the ad banner and footer that can block clicks on demoqa.com. */
    protected void openUrl(String url) {
        driver.get(url);
        removeAds();
    }

    protected void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "var ad = document.getElementById('fixedban'); if (ad) ad.remove();"
                  + "var footer = document.querySelector('footer'); if (footer) footer.remove();");
        } catch (Exception ignored) {
            // Not a problem if there is nothing to remove
        }
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Scrolls the element into the middle of the screen, then does a normal click. */
    protected void scrollAndClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Clicks using JavaScript. Useful for custom checkboxes that are hidden behind a label. */
    protected void jsClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        js.executeScript("arguments[0].click();", element);
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ---------- browser commands (wrapped so every page object can use them) ----------

    /** The title shown on the browser tab: driver.getTitle() */
    public String getBrowserTitle() {
        return driver.getTitle();
    }

    /** The address in the address bar: driver.getCurrentUrl() */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /** The HTML of the page: driver.getPageSource() */
    public String getPageSource() {
        return driver.getPageSource();
    }

    /** The Reload button: driver.navigate().refresh() */
    public void refreshPage() {
        driver.navigate().refresh();
    }

    /** The Back button: driver.navigate().back() */
    public void goBack() {
        driver.navigate().back();
    }

    /** The Forward button: driver.navigate().forward() */
    public void goForward() {
        driver.navigate().forward();
    }

    /** driver.manage().window().maximize() */
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void waitForUrlContains(String text) {
        wait.until(ExpectedConditions.urlContains(text));
    }

    public void waitForUrlToBe(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }
}