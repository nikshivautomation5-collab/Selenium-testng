package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.AlertsPage;
import com.demo.pages.BasePage;
import com.demo.pages.SauceLocatorsPage;
import com.demo.pages.SauceLoginPage;

public class AlertsTest extends BaseTest{
	
private BasePage basepage;
private SauceLoginPage loginpage;
private AlertsPage alertspage;

@BeforeMethod(alwaysRun=true)
public void initPages()
{
	basepage = new BasePage(getDriver());
	loginpage = new SauceLoginPage(getDriver());
	alertspage = new AlertsPage(getDriver());
}

@Test(description = "alert with Ok", enabled = false)
public void alertTest() throws InterruptedException
{
	basepage.getUrl();
	Thread.sleep(2000);
	alertspage.clickingOnJavaScrbtn();
	Assert.assertEquals(basepage.getCurrenturl(), "https://the-internet.herokuapp.com/javascript_alerts", "java Script alert Url is not matching");
/*	alertspage.clickingOnJavaScriptAlert();
	System.out.println("The text in alert is " +alertspage.alertsWithUsingWait().getText());
	alertspage.alertsWithUsingWait().accept();
	Assert.assertTrue(alertspage.verifySuccMSG(), "Successful msg is not getting displayed");
	
	//second Alert
	alertspage.clickingOnJSConfirmAlert();
	System.out.println("The text in confirm alert is "+alertspage.alertsWithoutUsingWait().getText());
	alertspage.alertsWithUsingWait().accept();
	Assert.assertTrue(alertspage.verifySuccMSG(), "Successful msg is not getting displayed");
	
	alertspage.clickingOnJSConfirmAlert();
	alertspage.alertsWithUsingWait().dismiss();
	Assert.assertTrue(alertspage.verifySuccMSG(), "Successful msg is not getting displayed");*/

	//third alert
	alertspage.clickingJSPromAler();
	System.out.println("The text in prompt alert is "+alertspage.alertsWithoutUsingWait().getText());
	Thread.sleep(3000);
	alertspage.alertsWithoutUsingWait().sendKeys("Shiva");
	Thread.sleep(3000);
	alertspage.alertsWithUsingWait().accept();
	Assert.assertTrue(alertspage.verifySuccMSG(), "Successful msg is not getting displayed");
	System.out.println("success message " +alertspage.verifySuccMSGget());
	
	alertspage.clickingJSPromAler();
	Thread.sleep(3000);
	alertspage.alertsWithUsingWait().dismiss();
	Assert.assertTrue(alertspage.verifySuccMSG(), "msg is not getting displayed");
	System.out.println("success message " +alertspage.verifySuccMSGget());
	
}
@Test(description="complete Flow", enabled = true)
public void complete() throws InterruptedException
{
	basepage.getUrl();
	Thread.sleep(2000);
	alertspage.clickingOnJavaScrbtn();
	Assert.assertEquals(basepage.getCurrenturl(), "https://the-internet.herokuapp.com/javascript_alerts", "java Script alert Url is not matching");
	//alertspage.clickingOnJSConfirmAlert();
	
	Assert.assertFalse(alertspage.isAlertPresent(), "Alert is not present");
	System.out.println("Alert is "+alertspage.isAlertPresent());
}

}
