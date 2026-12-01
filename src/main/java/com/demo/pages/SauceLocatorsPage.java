package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

import com.demo.config.ConfigReader;
//execution order will be based on method name alphabetical order
//whenever we give priority to test methods, then it wont consider alphabetical order
public class SauceLocatorsPage extends BasePage {
	protected static final String url = ConfigReader.get("saucedemo.url");
	public SauceLocatorsPage(WebDriver driver) {
		super(driver);
		
	}
	
	public void getUrl() {
		driver.get(url);
	}
	public boolean isUserNameFieldDisplayedByID()
	{
		return driver.findElement(By.id("user-name")).isDisplayed();
		
	}
	public String passwordFieldGetAttributeByname()
	{
		return driver.findElement(By.name("password")).getAttribute("type");
	}
	
	public String classNamegetTextLogo()
	{
		return driver.findElement(By.className("login_logo")).getText();
	}
	public int tagname()
	{
	return driver.findElements(By.tagName("div")).size();
	}
	public String linktext()
	{
		return driver.findElement(By.linkText("Facebook")).getText();
	}
public String partialLinkText()
{
	return driver.findElement(By.partialLinkText("Linked")).getText();
}


//CSS Locators 
public boolean cssById()
{
	return driver.findElement(By.cssSelector("button#react-burger-menu-btn")).isDisplayed();
}
public boolean cssClassName()
{
	return driver.findElement(By.cssSelector(".shopping_cart_link")).isDisplayed();
}
public String cssattributeValue()
{
	return driver.findElement(By.cssSelector("div[class='app_logo']")).getText();
}
public String tagclassnameattributevalue()
{
	return driver.findElement(By.cssSelector("div.footer_copy[data-test=\"footer-copy\"]")).getText();
}
public boolean cssstartswith()
{
	return driver.findElement(By.cssSelector("span[data-test^='title']")).isDisplayed();
}
public boolean cssEndswith()
{
	return driver.findElement(By.cssSelector("button[id$='labs-backpack']")).isEnabled();
}
public boolean cssContains()
{
	return driver.findElement(By.cssSelector("button[id*='react-burger-menu']")).isDisplayed();
}
public void getDirectChild()
{
	driver.findElement(By.cssSelector("div#shopping_cart_container > a.shopping_cart_link")).click();
}

//--------------xpaths---------------------------
public void xpathUsingText()
//tag[text()='value']
{
	driver.findElement(By.xpath("//button[text()='Checkout']")).click();
}
public boolean xpathUsingSingleAttributeValue()
{
	return driver.findElement(By.xpath("//input[@id='first-name']")).isDisplayed();
}
public void xpathUsingMultipleAttributeValue(String firsnam)
{
	WebElement firstname = driver.findElement(By.xpath("//input[@class='input_error form_input'][@id='first-name']"));
	firstname.sendKeys(firsnam);
}
public boolean xpathUsingAnd()
{
	return driver.findElement(By.xpath("//input[@class='input_error form_input' and @id='last-name']")).isDisplayed();
}
public void xpathUsingOr(String lasname)
{
	WebElement lastnam = driver.findElement(By.xpath("//input[@name='lastName' or @id='last-name']"));
	lastnam.sendKeys(lasname);
}
public boolean xpathUsingContains()
{
	return driver.findElement(By.xpath("//input[contains(@id,'postal-code')]")).isDisplayed();
}
public void xpathStartsWith(String zipcode)
{
	WebElement zipco = driver.findElement(By.xpath("//input[starts-with(@name,'postalCode')]"));
	zipco.sendKeys(zipcode);
}
//ends-with(not supported)
public String xpathIndex()
{
	driver.findElement(By.xpath("//input[@id='continue']")).click();
	return driver.findElement(By.xpath("//div[@class='summary_info']/div[4]")).getText();
}
public boolean xpathLast()
{
	return driver.findElement(By.xpath("(//div[@class='summary_info']/div)[last()]")).isDisplayed();
}
public void dynXpath(String sidebarval)
{
	driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
	driver.findElement(By.xpath("//a[text()='"+sidebarval+"']")).click();
}

	//driver.findElement(By.xpath(normalize-space()='Text'));
public void belowAboveelements(String user, String pass)
{
	driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.id("user-name"))).sendKeys(pass);
	driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.id("password"))).sendKeys(user);
}
}
