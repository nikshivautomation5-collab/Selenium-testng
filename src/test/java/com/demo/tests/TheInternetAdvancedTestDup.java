package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;

import com.demo.pages.TheInternetAdvancedPageDup;

public class TheInternetAdvancedTestDup extends BaseTest {

    private TheInternetAdvancedPageDup advancedPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpPage() {
        advancedPage = new TheInternetAdvancedPageDup(getDriver());
    }

    // ---------------- DOWNLOAD TEST ----------------

    @Test(description="file download",enabled=false)
    public void testFileDownload() {

        String downloadDirectory =  System.getProperty("user.home")
                + "/Downloads";

        advancedPage.openDownloadPage();

        String fileName = advancedPage.getFirstDownloadFileName();

        advancedPage.downloadFirstFile();

        Assert.assertTrue(
                advancedPage.isFileDownloaded(fileName, downloadDirectory),
                "File was not downloaded successfully: " + fileName
        );
    }

    // ---------------- DRAG AND DROP TEST ----------------

    @Test(description="drag and  drop",enabled=false)
    public void testDragAndDrop() {

        advancedPage.openDragDropPage();

        Assert.assertEquals(advancedPage.getColumnAText(), "A");
        Assert.assertEquals(advancedPage.getColumnBText(), "B");

        advancedPage.dragColumnAToB();

        Assert.assertEquals(
                advancedPage.getColumnAText(),
                "B",
                "Column A should contain B after drag and drop"
        );

        Assert.assertEquals(
                advancedPage.getColumnBText(),
                "A",
                "Column B should contain A after drag and drop"
        );
    }

    // ---------------- NESTED FRAMES TEST ----------------

    @Test(description="NESTED Frames",enabled=false)
    public void testNestedFrames() {

        advancedPage.openNestedFramesPage();

        // Left frame
        advancedPage.switchToLeftFrame();

        Assert.assertEquals(
                advancedPage.getFrameText(),
                "LEFT"
        );

        // Middle frame
        advancedPage.switchToMiddleFrame();

        Assert.assertEquals(
                advancedPage.getFrameText(),
                "MIDDLE"
        );

        // Right frame
        advancedPage.switchToRightFrame();

        Assert.assertEquals(
                advancedPage.getFrameText(),
                "RIGHT"
        );

        // Bottom frame
        advancedPage.switchToBottomFrame();

        Assert.assertEquals(
                advancedPage.getFrameText(),
                "BOTTOM"
        );

        advancedPage.switchToDefaultContent();
    }

    // ---------------- FLOATING MENU TEST ----------------

    @Test(description="Floating Menu",enabled=true)
    public void testFloatingMenu() {

        advancedPage.openFloatingMenuPage()
                .scrollToBottom();

        Assert.assertTrue(
                advancedPage.isFloatingMenuDisplayed(),
                "Floating menu is not displayed"
        );

        String menuText = advancedPage.getFloatingMenuText();

        Assert.assertTrue(menuText.contains("Home"));
        Assert.assertTrue(menuText.contains("About"));
        Assert.assertTrue(menuText.contains("Contact"));
    }
}