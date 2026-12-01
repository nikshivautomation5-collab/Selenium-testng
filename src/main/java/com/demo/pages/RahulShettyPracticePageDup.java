package com.demo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.demo.config.ConfigReader;

/**
 * https://rahulshettyacademy.com/AutomationPractice/
 *
 * Multiple window handles, scrolling, alerts, drag and drop, radio buttons and checkboxes.
 *
 * Note: this practice page has no drag-and-drop element (its sections are radio buttons, suggestions,
 * dropdown, checkboxes, windows, alerts, tables, mouse hover, iframe, show/hide). So addDragAndDropWidgets()
 * adds three small boxes to the page with JavaScript, and the drag commands work on those.
 */
public class RahulShettyPracticePageDup extends BasePageDup {

    private static final String URL = ConfigReader.get("rahulshetty.url");

    // ---------- radio buttons ----------
    private final By radioButtons = By.cssSelector("input[name='radioButton']");

    // ---------- checkboxes ----------
    private final By checkboxes = By.cssSelector("input[type='checkbox']");

    // ---------- windows ----------
    private final By openWindowButton = By.id("openwindow");
    private final By openTabLink      = By.id("opentab");

    // ---------- alerts ----------
    private final By nameField     = By.id("name");
    private final By alertButton   = By.id("alertbtn");
    private final By confirmButton = By.id("confirmbtn");

    // ---------- scrolling ----------
    private final By mouseHoverButton   = By.id("mousehover");
    private final By courseIframe       = By.id("courses-iframe");
    private final By fixedHeaderTable   = By.className("tableFixHead");

    // ---------- the boxes added by addDragAndDropWidgets ----------
    private final By dragSource = By.id("drag-source");
    private final By dropTarget = By.id("drop-target");
    private final By movableBox = By.id("movable-box");

    public RahulShettyPracticePageDup(WebDriver driver) {
        super(driver);
    }

    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver;
    }

    // =====================================================================
    // Opening the page
    // =====================================================================
    public RahulShettyPracticePageDup open() {
        driver.get(URL);
        waitForVisible(openWindowButton);
        return this;
    }

    // =====================================================================
    // 1. RADIO BUTTONS   (values: radio1, radio2, radio3; only one can be selected)
    // =====================================================================
    public int countRadioButtons() {
        return driver.findElements(radioButtons).size();
    }

    public RahulShettyPracticePageDup selectRadioButton(String value) {
        driver.findElement(By.cssSelector("input[value='" + value + "']")).click();
        return this;
    }

    public boolean isRadioButtonSelected(String value) {
        return driver.findElement(By.cssSelector("input[value='" + value + "']")).isSelected();
    }

    /** The value of the selected radio button, or null when none is selected. */
    public String getSelectedRadioValue() {
        for (WebElement radio : driver.findElements(radioButtons)) {
            if (radio.isSelected()) {
                return radio.getDomProperty("value");
            }
        }
        return null;
    }

    // =====================================================================
    // 2. CHECKBOXES   (Option1, Option2, Option3; each is independent)
    //    Selenium has no check()/uncheck(): look at isSelected(), click only when needed.
    // =====================================================================
    public int countCheckboxes() {
        return driver.findElements(checkboxes).size();
    }

    private WebElement option(int number) {
        return driver.findElement(By.id("checkBoxOption" + number));//doubt
    }

    public RahulShettyPracticePageDup checkOption(int number) {
        WebElement box = option(number);
        if (!box.isSelected()) {
            box.click();
        }
        return this;
    }

    public RahulShettyPracticePageDup uncheckOption(int number) {
        WebElement box = option(number);
        if (box.isSelected()) {
            box.click();
        }
        return this;
    }

    public boolean isOptionChecked(int number) {
        return option(number).isSelected();
    }

    public RahulShettyPracticePageDup checkAllOptions() {
        for (int number = 1; number <= countCheckboxes(); number++) {
            checkOption(number);
        }
        return this;
    }

    public void uncheckAllOptions() {
        for (int number = 1; number <= countCheckboxes(); number++) {
            uncheckOption(number);
        }
       // return this;
    }

    /** The values (option1, option2 ...) of the checked boxes. */
    public List<String> getCheckedValues() {
        List<String> values = new ArrayList<>();
        for (WebElement box : driver.findElements(checkboxes)) {
            if (box.isSelected()) {
                values.add(box.getDomProperty("value"));
            }
        }
        return values;
    }

    // =====================================================================
    // 3. MULTIPLE WINDOW HANDLES
    //    Every window or tab has its own handle (an id). Selenium controls ONE window at a time:
    //    driver.switchTo().window(handle) chooses which one.
    // =====================================================================
    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    /** The handles of all open windows and tabs. */
    public List<String> getWindowHandles() {
        return new ArrayList<>(driver.getWindowHandles());
    }

    /** The "Open Window" button opens a new window. Waits until the expected number of windows is open. */
    public RahulShettyPracticePageDup clickOpenWindowButton(int expectedWindowCount) {
        click(openWindowButton);
        wait.until(ExpectedConditions.numberOfWindowsToBe(expectedWindowCount));
        return this;
    }

    /** The "Open Tab" link opens a new tab. Waits until the expected number of windows is open. */
    public RahulShettyPracticePageDup clickOpenTabLink(int expectedWindowCount) {
        click(openTabLink);
        wait.until(ExpectedConditions.numberOfWindowsToBe(expectedWindowCount));
        return this;
    }

    public RahulShettyPracticePageDup switchToWindow(String handle) {
        driver.switchTo().window(handle);
        return this;
    }

    /** Closes the window Selenium is controlling now. Switch to another window afterwards. */
    public RahulShettyPracticePageDup closeCurrentWindow() {
        driver.close();
        return this;
    }

    // =====================================================================
    // 4. ALERTS   (the page has an Alert button and a Confirm button; both use the name field)
    // =====================================================================
    public RahulShettyPracticePageDup enterName(String name) {
        type(nameField, name);
        return this;
    }

    public RahulShettyPracticePageDup clickAlertButton() {
        click(alertButton);
        return this;
    }

    public RahulShettyPracticePageDup clickConfirmButton() {
        click(confirmButton);
        return this;
    }

    private Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    /** Reads the message WITHOUT closing the pop-up. */
    public String getAlertText() {
        return waitForAlert().getText();
    }

    /** Clicks OK. */
    public RahulShettyPracticePageDup acceptAlert() {
        waitForAlert().accept();
        return this;
    }

    /** Clicks Cancel (only a Confirm has a Cancel button). */
    public RahulShettyPracticePageDup dismissAlert() {
        waitForAlert().dismiss();
        return this;
    }

    public boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public String getNameFieldValue() {
        return driver.findElement(nameField).getDomProperty("value");
    }

    // =====================================================================
    // 5. SCROLLING
    // =====================================================================

    /** How far the page is scrolled down, in pixels. */
    public long getPageScrollPosition() {
        return ((Number) js().executeScript("return window.pageYOffset;")).longValue();
    }

    public boolean isScrolledToBottom() {
        return (Boolean) js().executeScript(
                "return (window.innerHeight + window.pageYOffset) >= (document.body.scrollHeight - 2);");
    }

    /** JavaScript: scroll the page down by a number of pixels. */
    public RahulShettyPracticePageDup scrollByPixelsUsingJavaScript(int pixels) {
        js().executeScript("window.scrollBy(0, arguments[0]);", pixels);
        return this;
    }

    /** Actions class (Selenium 4): scroll the page down by a number of pixels. */
    public RahulShettyPracticePageDup scrollByPixelsUsingActions(int pixels) {
        new Actions(driver).scrollByAmount(0, pixels).perform();
        return this;
    }

    public RahulShettyPracticePageDup scrollToBottom() {
        js().executeScript("window.scrollTo(0, document.body.scrollHeight);");
        return this;
    }

    public RahulShettyPracticePageDup scrollToTop() {
        js().executeScript("window.scrollTo(0, 0);");
        return this;
    }

    /** JavaScript: bring an element into view. */
    public RahulShettyPracticePageDup scrollToMouseHoverButtonUsingJavaScript() {
        js().executeScript("arguments[0].scrollIntoView({block: 'center'});", driver.findElement(mouseHoverButton));
        return this;
    }

    /** Actions class (Selenium 4): scroll until the element is in view. */
    public RahulShettyPracticePageDup scrollToMouseHoverButtonUsingActions() {
        new Actions(driver).scrollToElement(driver.findElement(mouseHoverButton)).perform();
        return this;
    }

    /** True when the Mouse Hover button is fully inside the visible part of the page. */
    public boolean isMouseHoverButtonInView() {
        return (Boolean) js().executeScript(
                "var r = arguments[0].getBoundingClientRect();"
                + "return r.top >= 0 && r.bottom <= window.innerHeight;",
                driver.findElement(mouseHoverButton));
    }

    /** True when at least part of the iframe at the bottom of the page is visible. */
    public boolean isIframePartlyInView() {
        return (Boolean) js().executeScript(
                "var r = arguments[0].getBoundingClientRect();"
                + "return r.top < window.innerHeight && r.bottom > 0;",
                driver.findElement(courseIframe));
    }

    // Scrolling INSIDE an element: the "Web Table Fixed header" is a small box with its own scroll bar
    public RahulShettyPracticePageDup scrollFixedHeaderTableToBottom() {
        js().executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", driver.findElement(fixedHeaderTable));
        return this;
    }

    public RahulShettyPracticePageDup scrollFixedHeaderTableToTop() {
        js().executeScript("arguments[0].scrollTop = 0;", driver.findElement(fixedHeaderTable));
        return this;
    }

    public long getFixedHeaderTableScrollPosition() {
        return ((Number) js().executeScript("return arguments[0].scrollTop;",
                driver.findElement(fixedHeaderTable))).longValue();
    }

    /** True when the table has more rows than fit in its box (so it can scroll). */
    public boolean isFixedHeaderTableScrollable() {
        return (Boolean) js().executeScript("return arguments[0].scrollHeight > arguments[0].clientHeight;",
                driver.findElement(fixedHeaderTable));
    }

    // =====================================================================
    // 6. DRAG AND DROP   (on three boxes added to the page; the page itself has none)
    // =====================================================================
    public RahulShettyPracticePageDup addDragAndDropWidgets() {
        js().executeScript("""
            function addBox(id, text, left, background, border) {
                var box = document.createElement('div');
                box.id = id;
                box.textContent = text;
                box.style.cssText = 'position:fixed;top:160px;left:' + left + 'px;width:120px;height:60px;'
                    + 'z-index:99999;user-select:none;box-sizing:border-box;padding:6px;background:' + background
                    + ';border:' + border;
                document.body.appendChild(box);
                return box;
            }
            var source  = addBox('drag-source', 'Drag me', 20, '#efe', '2px solid #333');
            var target  = addBox('drop-target', 'Drop here', 220, '#ffd', '2px dashed #333');
            var movable = addBox('movable-box', 'Move me', 420, '#eef', '2px solid #333');

            // drag and drop built from mouse events: press on the source, release on the target
            window.dragging = false;
            source.addEventListener('mousedown', function (e) { window.dragging = true; e.preventDefault(); });
            target.addEventListener('mouseup', function () {
                if (window.dragging) { target.textContent = 'Dropped!'; }
            });

            // a box that follows the mouse while the button is held down
            var drag = null;
            movable.addEventListener('mousedown', function (e) {
                drag = { x: e.clientX, y: e.clientY, left: movable.offsetLeft, top: movable.offsetTop };
                e.preventDefault();
            });
            document.addEventListener('mousemove', function (e) {
                if (drag) {
                    movable.style.left = (drag.left + e.clientX - drag.x) + 'px';
                    movable.style.top  = (drag.top  + e.clientY - drag.y) + 'px';
                }
            });
            document.addEventListener('mouseup', function () { drag = null; window.dragging = false; });
            """);
        waitForVisible(dragSource);
        return this;
    }

    /** dragAndDrop(source, target): press on the source, move to the target, release. */
    public RahulShettyPracticePageDup dragSourceOntoTarget() {
        new Actions(driver).dragAndDrop(driver.findElement(dragSource), driver.findElement(dropTarget)).perform();
        return this;
    }

    public String getDropTargetText() {
        return driver.findElement(dropTarget).getText();
    }

    /** dragAndDropBy(element, x, y): press on the element, move by x and y pixels, release. */
    public RahulShettyPracticePageDup dragMovableBoxBy(int xOffset, int yOffset) {
        new Actions(driver).dragAndDropBy(driver.findElement(movableBox), xOffset, yOffset).perform();
        return this;
    }

    public Point getMovableBoxLocation() {
        return driver.findElement(movableBox).getLocation();
    }
}