package com.demo.pages;

import java.io.File;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.demo.config.ConfigReader;

public class TheInternetAdvancedPageDup extends BasePage {

    private final WebDriverWait wait;

    private final String DOWNLOAD_URL =
            ConfigReader.get("internet.download.url");

    private final String DRAGDROP_URL =
            ConfigReader.get("internet.dragdrop.url");

    private final String NESTED_FRAMES_URL =
            ConfigReader.get("internet.nestedframes.url");

    private final String FLOATING_MENU_URL =
            ConfigReader.get("internet.floatingmenu.url");

    // Download locators
    private final By downloadLinks = By.cssSelector("#content a");

    // Drag and drop locators
    private final By columnA = By.id("column-a");
    private final By columnB = By.id("column-b");

    // Nested frames
    private final By frameBody = By.tagName("body");

    // Floating menu
    private final By floatingMenu = By.id("menu");

    public TheInternetAdvancedPageDup(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------------- DOWNLOAD ----------------

    public TheInternetAdvancedPageDup openDownloadPage() {
        driver.get(DOWNLOAD_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(downloadLinks));
        return this;
    }

    public String getFirstDownloadFileName() {
        List<WebElement> links = driver.findElements(downloadLinks);

        if (links.isEmpty()) {
            throw new RuntimeException("No download files are available.");
        }

        String href = links.get(1).getAttribute("href");
        return href.substring(href.lastIndexOf("/") + 1);
    }

    public TheInternetAdvancedPageDup downloadFirstFile() {
        wait.until(ExpectedConditions.elementToBeClickable(
                driver.findElements(downloadLinks).get(1)
        )).click();

        return this;
    }

    public boolean isFileDownloaded(String fileName, String downloadDirectory) {

        Path filePath = Path.of(downloadDirectory, fileName);
        long endTime = System.currentTimeMillis() + 15000;

        while (System.currentTimeMillis() < endTime) {
            if (Files.exists(filePath)
                    && !Files.exists(Path.of(filePath + ".crdownload"))) {
                return true;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Download wait was interrupted.", e);
            }
        }

        return false;
    }

    // ---------------- DRAG AND DROP ----------------

    public TheInternetAdvancedPageDup openDragDropPage() {
        driver.get(DRAGDROP_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(columnA));
        wait.until(ExpectedConditions.visibilityOfElementLocated(columnB));
        return this;
    }

    public TheInternetAdvancedPageDup dragColumnAToB() {

        WebElement source = wait.until(
                ExpectedConditions.visibilityOfElementLocated(columnA));

        WebElement target = wait.until(
                ExpectedConditions.visibilityOfElementLocated(columnB));

        new Actions(driver)
                .clickAndHold(source)
                .moveToElement(target)
                .release()
                .perform();

        return this;
    }

    public String getColumnAText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(columnA)
        ).getText();
    }

    public String getColumnBText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(columnB)
        ).getText();
    }

    // ---------------- NESTED FRAMES ----------------

    public TheInternetAdvancedPageDup openNestedFramesPage() {
        driver.get(NESTED_FRAMES_URL);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-top"));
        return this;
    }

    public TheInternetAdvancedPageDup switchToLeftFrame() {
        driver.switchTo().frame("frame-left");
        return this;
    }

    public TheInternetAdvancedPageDup switchToMiddleFrame() {
        driver.switchTo().defaultContent();

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-top"));
        driver.switchTo().frame("frame-middle");

        return this;
    }

    public TheInternetAdvancedPageDup switchToRightFrame() {
        driver.switchTo().defaultContent();

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-top"));
        driver.switchTo().frame("frame-right");

        return this;
    }

    public TheInternetAdvancedPageDup switchToBottomFrame() {
        driver.switchTo().defaultContent();

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-bottom"));
        return this;
    }

    public String getFrameText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(frameBody)
        ).getText();
    }

    public TheInternetAdvancedPageDup switchToDefaultContent() {
        driver.switchTo().defaultContent();
        return this;
    }

    // ---------------- FLOATING MENU ----------------

    public TheInternetAdvancedPageDup openFloatingMenuPage() {
        driver.get(FLOATING_MENU_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(floatingMenu));
        return this;
    }

    public TheInternetAdvancedPageDup scrollToBottom() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight)");

        return this;
    }

    public boolean isFloatingMenuDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(floatingMenu)
        ).isDisplayed();
    }

    public String getFloatingMenuText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(floatingMenu)
        ).getText();
    }
}