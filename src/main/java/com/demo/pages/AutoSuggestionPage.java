package com.demo.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Step;

public class AutoSuggestionPage extends BasePage {

    private final WebDriverWait wait;

    private final By tagsInput = By.id("tags");

    private final By suggestions =
            By.cssSelector("ul.ui-autocomplete .ui-menu-item-wrapper");

    public AutoSuggestionPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open autocomplete application: {url}")
    public void openPage(String url) {
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(tagsInput));
    }

    @Step("Enter search text: {text}")
    public void enterText(String text) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(tagsInput));

        input.clear();
        input.sendKeys(text);
    }

    @Step("Get all autocomplete suggestions")
    public List<String> getSuggestions() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(suggestions));

        return driver.findElements(suggestions)
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    @Step("Select suggestion using mouse: {suggestion}")
    public void selectSuggestion(String suggestion) {
        By suggestionLocator = By.xpath(
                "//ul[contains(@class,'ui-autocomplete')]"
                + "//div[normalize-space()='" + suggestion + "']");

        wait.until(ExpectedConditions.elementToBeClickable(suggestionLocator))
                .click();
    }

    @Step("Select suggestion using keyboard")
    public void selectSuggestionUsingKeyboard() {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(tagsInput));

        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ENTER);
    }

    @Step("Get entered autocomplete value")
    public String getEnteredValue() {
        return driver.findElement(tagsInput).getAttribute("value");
    }

    @Step("Check whether autocomplete suggestions are displayed")
    public boolean areSuggestionsDisplayed() {
        return driver.findElements(suggestions)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    @Step("Clear autocomplete search field")
    public void clearSearch() {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(tagsInput));

        input.clear();
    }
}