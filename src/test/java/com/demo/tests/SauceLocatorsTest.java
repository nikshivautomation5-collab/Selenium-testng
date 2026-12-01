package com.demo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.SauceLocatorsPage;
import com.demo.pages.SauceLoginPage;

public class SauceLocatorsTest extends BaseTest {
	
	private SauceLocatorsPage locatorspage;
	private SauceLoginPage loginpage;
	
	@BeforeMethod(alwaysRun=true)
	public void initPages()
	{
		locatorspage = new SauceLocatorsPage(getDriver());
		loginpage = new SauceLoginPage(getDriver());
	}
	@Test(description  = "Basic Locators id, name, classname & tagname" , enabled = false)
	public void basicLocators()
	{
		//locatorspage = new SauceLocatorsPage(getDriver());
		//loginpage = new SauceLoginPage(getDriver());
		locatorspage.getUrl();
		Assert.assertTrue(locatorspage.isUserNameFieldDisplayedByID(), "Username element in UI is not displayed by id!!!");
		Assert.assertEquals(locatorspage.passwordFieldGetAttributeByname(),"password", "password is not the type attribute value!!");
	System.out.println("Type attribute value is " +locatorspage.passwordFieldGetAttributeByname());
Assert.assertEquals(locatorspage.classNamegetTextLogo(), "Swag Labs", "Swaglabs is not the correct logo name!!!");
Assert.assertEquals(locatorspage.tagname(),14,"The count is mismatching!!");
loginpage.userpass("standard_user", "secret_sauce");
loginpage.lgn();
Assert.assertEquals(locatorspage.linktext(), "Facebook","Link text is not matching!!!");
Assert.assertEquals(locatorspage.partialLinkText(), "LinkedIn", "Partial link text value is not matching!!!");
	}
	
	@Test(description="CSS Selectors id,classname,attribute=value,startswith,endswith", enabled=false)
	public void cssLocators()
	{
		//locatorspage = new SauceLocatorsPage(getDriver());
		//loginpage = new SauceLoginPage(getDriver());
		locatorspage.getUrl();
		loginpage.userpass("standard_user", "secret_sauce");
		loginpage.lgn();
		Assert.assertEquals(loginpage.getCurrenturl(), "https://www.saucedemo.com/inventory.html", "Inventory page url is not matching!!!!");
		Assert.assertEquals(locatorspage.cssById(),true, "Open Menu is not displayed by ID");
		Assert.assertTrue(locatorspage.cssClassName(),"Cart is not able to identified using classname");
		Assert.assertEquals(locatorspage.cssattributeValue(), "Swag Labs", "Page logo value is not matching while using the css attribute value");
		System.out.println("footer value is " +locatorspage.tagclassnameattributevalue());
		//Assert.assertTrue(locatorspage.cssstartswith(), "The ")
		Assert.assertTrue(locatorspage.cssstartswith(), "The products is not diaplayed usins startswith");
		Assert.assertEquals(locatorspage.cssEndswith(), true , "Add to cart is visible using attribute id and having ends with");
		Assert.assertEquals(locatorspage.cssContains(), true , "the open menu is not displayed");
		locatorspage.getDirectChild();
		Assert.assertEquals(locatorspage.getCurrenturl(), "https://www.saucedemo.com/cart.html" , "Cart url is not matching!!");
	}
	
	//-------------------xpath----------------------------
	@Test(description="xpaths", enabled = false)
	public void xpaths() throws InterruptedException
	{
		//locatorspage = new SauceLocatorsPage(getDriver());
		//loginpage = new SauceLoginPage(getDriver());
		locatorspage.getUrl();
		loginpage.userpass("standard_user", "secret_sauce");
		loginpage.lgn();
		locatorspage.getDirectChild();
		locatorspage.xpathUsingText();
		locatorspage.xpathUsingSingleAttributeValue();
		Thread.sleep(3000);
		locatorspage.xpathUsingMultipleAttributeValue("Nikhila");
		Thread.sleep(3000);
		Assert.assertEquals(locatorspage.xpathUsingAnd(), true , "Password field is not displayed");
		locatorspage.xpathUsingOr("Shiva");
		Assert.assertEquals(locatorspage.xpathUsingContains(), true , "Zipcode field is not displayed");
		locatorspage.xpathStartsWith("560037");
		Thread.sleep(3000);
		Assert.assertEquals(locatorspage.xpathIndex().contains("Free Pony Express"), true, "Message is not matching!!!" );
		System.out.println("Price Total is " +locatorspage.xpathLast());
		Assert.assertTrue(locatorspage.xpathLast(),"Price Total is not displayed" );
	}
		
	@Test(description= "Dynamic Xpath", enabled=false)
	public void dynamicXpath() throws InterruptedException
	{
		locatorspage.getUrl();
		loginpage.userpass("standard_user", "secret_sauce");
		loginpage.lgn();
		Thread.sleep(3000);
		locatorspage.dynXpath("About");
		System.out.println(locatorspage.getTitle());
			Assert.assertEquals(locatorspage.getTitle(), "Sauce Labs: Cross Browser, Mobile & AI Test Automation" , "Title is not matching!!");
			Assert.assertEquals(locatorspage.getCurrenturl(), "https://saucelabs.com/", "About URL is not matching");
	}
	@Test(description= "Selenium 4 relative locators above & below", enabled=true)
	public void selenium4locators() throws InterruptedException
	{
		locatorspage.getUrl();
		Thread.sleep(2000);
		locatorspage.belowAboveelements("Nik", "Shiv");
		Thread.sleep(2000);
	}
}
