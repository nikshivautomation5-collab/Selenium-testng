package com.demo.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.config.ConfigReader;

import com.demo.pages.SauceDemoDropDownPageDup;

public class SauceDemoDropdownTestDup extends BaseTest {

    private SauceDemoDropDownPageDup dropdownPage;

    private static final String USER =
            ConfigReader.get("saucedemo.username");

    private static final String PASSWORD =
            ConfigReader.get("saucedemo.password");

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        dropdownPage = new SauceDemoDropDownPageDup(getDriver());

        dropdownPage.open().loginAs(USER, PASSWORD);

        Assert.assertTrue(
                dropdownPage.isProductsPageDisplayed(),
                "Products page is not displayed"
        );
    }

    // 1. Select by visible text
    @Test(description = "Select dropdown by visible text",enabled=false)
    public void testSelectByVisibleText() throws InterruptedException {
        dropdownPage.selectByVisibleText("Price (low to high)");
Thread.sleep(20000);
        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Price (low to high)"
        );
    }

    // 2. Select by value
    @Test(description = "Select dropdown by value",enabled=false)
    public void testSelectByValue() {
        dropdownPage.selectByValue("za");

        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Name (Z to A)"
        );
    }

    // 3. Select by index
    @Test(description = "Select dropdown by index",enabled=false)
    public void testSelectByIndex() {
        dropdownPage.selectByIndex(2);

        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Price (low to high)"
        );
    }

    // 4. Get selected option
    @Test(description = "Get selected dropdown option",enabled=false)
    public void testGetSelectedOption() {
        String selectedOption = dropdownPage.getSelectedOption();

        System.out.println("Selected option: " + selectedOption);

        Assert.assertEquals(selectedOption, "Name (A to Z)");
    }

    // 5. Get all dropdown options
    @Test(description = "Get all dropdown options",enabled=false)
    public void testGetAllDropdownOptions() {
        List<String> options =
                dropdownPage.getAllDropdownOptions();

        for (String option : options) {
            System.out.println(option);
        }

        Assert.assertEquals(options.size(), 4);
    }

    // 6. Check if dropdown supports multiple selections
    @Test(description = "Check whether dropdown is multi-select",enabled=true)
    public void testIsMultipleSelect() {
        Assert.assertFalse(
                dropdownPage.isMultipleSelect(),
                "Product sort dropdown should be single-select"
        );
    }

    // 7. Sort products by name A-Z
    @Test(description = "Sort products by name A-Z",enabled=false)
    public void testSortProductsByNameAscending() {
        dropdownPage.selectByVisibleText("Name (A to Z)");

        List<String> actualNames =
                dropdownPage.getAllProductNames();

        List<String> sortedNames =
                new java.util.ArrayList<>(actualNames);

        sortedNames.sort(String.CASE_INSENSITIVE_ORDER);

        Assert.assertEquals(actualNames, sortedNames);
    }

    // 8. Sort products by price low to high
    @Test(description = "Sort products by price low to high",enabled=false)
    public void testSortProductsByPriceAscending() {
        dropdownPage.selectByVisibleText("Price (low to high)");

        List<Double> actualPrices =
                dropdownPage.getAllProductPrices();

        List<Double> sortedPrices =
                new java.util.ArrayList<>(actualPrices);

        sortedPrices.sort(Double::compareTo);

        Assert.assertEquals(actualPrices, sortedPrices);
    }
}