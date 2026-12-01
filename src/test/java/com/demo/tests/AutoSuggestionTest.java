package com.demo.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.config.ConfigReader;
import com.demo.pages.AutoSuggestionPage;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("UI Automation")
@Feature("Autocomplete Functionality")
public class AutoSuggestionTest extends BaseTest {

    private AutoSuggestionPage autoSuggestionPage;

    @BeforeMethod
    public void initializePage() {
        autoSuggestionPage = new AutoSuggestionPage(getDriver());

        autoSuggestionPage.openPage(
                ConfigReader.get("jqueryui.autocomplete.url"));
    }

    @Test(priority = 1)
    @Story("Verify autocomplete suggestions")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that Java-related suggestions are displayed when the user enters ja")
    public void verifyJavaSuggestions() {

        autoSuggestionPage.enterText("ja");

        List<String> suggestions = autoSuggestionPage.getSuggestions();

        Assert.assertTrue(
                suggestions.contains("Java"),
                "Java suggestion is not displayed");

        Assert.assertTrue(
                suggestions.contains("JavaScript"),
                "JavaScript suggestion is not displayed");
    }

    @Test(priority = 2)
    @Story("Select suggestion using mouse")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the user can select Java using the mouse")
    public void verifyMouseSelection() {

        autoSuggestionPage.enterText("ja");

        autoSuggestionPage.getSuggestions();

        autoSuggestionPage.selectSuggestion("Java");

        String selectedValue = autoSuggestionPage.getEnteredValue();

        Assert.assertEquals(
                selectedValue,
                "Java",
                "Selected value does not match Java");
    }

    @Test(priority = 3)
    @Story("Select suggestion using keyboard")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the user can select an autocomplete suggestion using keyboard keys")
    public void verifyKeyboardSelection() {

        autoSuggestionPage.enterText("py");

        autoSuggestionPage.getSuggestions();

        autoSuggestionPage.selectSuggestionUsingKeyboard();

        String selectedValue = autoSuggestionPage.getEnteredValue();

        Assert.assertEquals(
                selectedValue,
                "Python",
                "Keyboard selection failed");
    }

    @Test(priority = 4)
    @Story("Verify invalid search")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify that no suggestions are displayed for an invalid search value")
    public void verifyInvalidSearch() {

        autoSuggestionPage.enterText("xyz123");

        Assert.assertFalse(
                autoSuggestionPage.areSuggestionsDisplayed(),
                "Suggestions should not be displayed for invalid input");
    }
}