package com.demo.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.demo.config.ConfigReader;


//In the Selenium Page Object Model (POM), a BasePage is commonly a parent class that contains 
//shared functionality used by multiple page classes by extending the base class
public class BasePage {
protected WebDriver driver;
private WebDriverWait wait;

//Once the constructor assigns a WebDriver reference, you cannot reassign 
//the field to another reference.
public BasePage(WebDriver driver)
{
	this.driver=driver; //mandatory
	//Implicit Wait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//optional and applicable for all elements in all page class. we can use any one wait. mostly we use ExplicitWait
	//Explicit Wait
	this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));//optional and applicable for all elements in all page class.
	//or we can write like this for explicit Wait
	  this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
	  //or we can write like this for Explicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
}
protected static final String url = ConfigReader.get("herokuapp.url");
//protected static final String url = ConfigReader.get("rahulshetty.radio.check.url");

public void getUrl()
{
	driver.get(url);
	
}

/*public String getTitle()
{
	return driver.getTitle();
}*/

public String getTitle()
{
	String title = driver.getTitle();
	return title;
}

public String getCurrenturl()
{
 return driver.getCurrentUrl();

}

public String getPagesource()
{
	return driver.getPageSource();
}

public void refreshPage()
{
	driver.navigate().refresh();
}

public void navigateBack()
{
	driver.navigate().back();
}
public void forward()
{
	driver.navigate().forward();
}
//--------Switching to alert using Switch command-----
public Alert alertsWithoutUsingWait()
{
	return driver.switchTo().alert();
}
public void accept()
{
	alertsWithoutUsingWait().accept();
}
public void dismiss()
{
	alertsWithoutUsingWait().dismiss();
}
public String getAlertText()
{
	return alertsWithoutUsingWait().getText();
}
//-----switching to alert using explicit wait with expected condition---
public Alert alertsWithUsingWait()
{
	return wait.until(ExpectedConditions.alertIsPresent());
}
}
