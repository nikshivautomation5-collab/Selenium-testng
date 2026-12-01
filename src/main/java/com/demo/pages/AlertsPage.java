package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage {
	
	private final By clickonJavaScrAlertbtn = By.xpath("//ul/li/a[text()='JavaScript Alerts']");
	private final By clickingonJavaScriptAlert = By.xpath("//button[text()='Click for JS Alert']");
	private final By clickingonConfirmAlert = By.xpath("//button[text()='Click for JS Confirm']");
	private final By verifysuccessmsgOk = By.xpath("//p[@id='result']");
	//private final By verifysuccessmsgOkForJSConfirmAler = By.xpath("//p[text()='You clicked: Ok']");
	//private final By verifysuccessmsgCancelForJSConfirmAler = By.xpath("//p[text()='You clicked: Cancel']");
	private final By clickingOnJSPromptAler = By.xpath("//button[text()='Click for JS Prompt']");
	
	public AlertsPage(WebDriver driver) {
		super(driver);
	}
	public void clickingOnJavaScrbtn()
	{
		driver.findElement(clickonJavaScrAlertbtn).click();
	}
	
	public void clickingOnJavaScriptAlert()
	{
		driver.findElement(clickingonJavaScriptAlert).click();
	}
	 public boolean verifySuccMSG()
	    {
	    	return driver.findElement(verifysuccessmsgOk).isDisplayed();
	    }
	 public String verifySuccMSGget()
	    {
	    	return driver.findElement(verifysuccessmsgOk).getText();
	    }
	public void clickingOnJSConfirmAlert()
	{
		driver.findElement(clickingonConfirmAlert).click();
	}

	public void clickingJSPromAler()
	{
		driver.findElement(clickingOnJSPromptAler).click();
	}
	public boolean isAlertPresent()
	{
		try
		{
			driver.switchTo().alert();
			return true;
		}
		catch(NoAlertPresentException e)
		{
			return false;
		}
	}
}
