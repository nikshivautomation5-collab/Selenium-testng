package com.demo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.demo.config.ConfigReader;

public class SauceDemoDropDownPageDup extends BasePageDup {
	// private final WebDriver driver;
    private static final String URL = ConfigReader.get("saucedemo.url");

    // Locators
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By productList   = By.className("inventory_list");

    // Locators
    private final By inventoryContainer =
            By.id("inventory_container");

    private final By sortDropdown =
            By.className("product_sort_container");

    private final By productNames =
            By.className("inventory_item_name");

    private final By productPrices =
            By.className("inventory_item_price");

    public SauceDemoDropDownPageDup(WebDriver driver) {
        super(driver);
    }
    public SauceDemoDropDownPageDup open() {
        driver.get(URL);
        waitForVisible(loginButton);
        return this;
    }
    public SauceDemoDropDownPageDup loginAs(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        waitForVisible(productList);
        return this;
    }

    // Verify products page is displayed
    public boolean isProductsPageDisplayed() {
        return waitForVisible(inventoryContainer).isDisplayed();
    }

    // Get dropdown element
    public WebElement getDropdownElement() {
        return waitForVisible(sortDropdown);
    }

    // Create Select object
    private Select getSortDropdown() {
        return new Select(getDropdownElement());
    }

    // 1. Select dropdown option by visible text
    public void selectByVisibleText(String option) {
        getSortDropdown().selectByVisibleText(option);
    }

    // 2. Select dropdown option by value
    public void selectByValue(String value) {
        getSortDropdown().selectByValue(value);
    }

    // 3. Select dropdown option by index
    public void selectByIndex(int index) {
        getSortDropdown().selectByIndex(index);
    }

    // 4. Get selected option
    public String getSelectedOption() {
        return getSortDropdown()
                .getFirstSelectedOption()
                .getText();
    }

    // 5. Get all dropdown options
    public List<String> getAllDropdownOptions() {
        List<String> options = new ArrayList<>();

        for (WebElement option : getSortDropdown().getOptions()) {
            options.add(option.getText());
        }

        return options;
    }

    // 6. Check whether dropdown is a multi-select
    public boolean isMultipleSelect() {
        return getSortDropdown().isMultiple();
    }

    // 7. Get all product names after sorting
    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();

        for (WebElement product :
                driver.findElements(productNames)) {
            names.add(product.getText());
        }

        return names;
    }

    // 8. Get all product prices after sorting
    public List<Double> getAllProductPrices() {
        List<Double> prices = new ArrayList<>();

        for (WebElement price :
                driver.findElements(productPrices)) {
            String text = price.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(text));
        }

        return prices;
    }
}