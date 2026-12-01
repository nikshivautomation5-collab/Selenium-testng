package com.demo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertListContains;

import org.testng.Assert;
import com.demo.base.BaseTest;
import com.demo.config.ConfigReader;
import com.demo.pages.BasePage;
import com.demo.pages.SauceLoginPage;

public class SauceLoginTest extends BaseTest{
	
	
		private SauceLoginPage loginpage;
	
	
	@Test(description ="valid login", enabled = true)
	
		public void validLogin() throws InterruptedException
		{
		 loginpage = new SauceLoginPage(getDriver());
		loginpage.getUrl();
		//loginpage.userName("standard_user");
		Assert.assertEquals(loginpage.getTitle(), "Swag Labs");
		Assert.assertEquals(loginpage.getCurrenturl(), "https://www.saucedemo.com/", "Current URL is not matching");
		//Assert.assertEquals(logTest.pageSource().contains("Log"), "Login", " Acutal and Expected value of Login is not matching");
		Assert.assertTrue(loginpage.getPagesource().contains("Log")," Acutal and Expected value of Login is not matching");
		Assert.assertEquals(loginpage.loginisEnabled(), true, "Login Button is Not Enabled");
		//loginpage.userAndPassword("standard_user", "secret_sauce");
		loginpage.userpass("standard_user", "secret_sauce");
		loginpage.lgn();
		Assert.assertEquals(loginpage.successloginproduct(), true , "Product is not visible after Successful login");
		loginpage.addtoCart();
		loginpage.clickAddtoCart();
		Thread.sleep(10000);
		loginpage.navigateBack();
		Thread.sleep(10000);
		Assert.assertEquals(loginpage.getCurrenturl(), "https://www.saucedemo.com/inventory.html", "Url is not matching");
		
		loginpage.refreshPage();
		Assert.assertEquals(loginpage.getCurrenturl(), "https://www.saucedemo.com/inventory.html", "Url is not matching");
		loginpage.forward();
		Assert.assertEquals(loginpage.cartpageVerify(), "Your Cart","Text is incorrect");
		}
	
	@Test(description ="username null and valid password" , enabled= false)
	public void usernullAndPass() throws InterruptedException
	{
		loginpage = new SauceLoginPage(getDriver());
		loginpage.getUrl();
		loginpage.userpass("", "secret_sauce");
		Thread.sleep(5000);
		loginpage.lgn();
		Assert.assertEquals(loginpage.errorMessage(),"Epic sadface: Username is required","Error message is not matching");
		
	}
	
	@Test(description="valid username & null password", enabled = false)
	
		public void validUserNullPass() throws InterruptedException
		{
			loginpage = new SauceLoginPage(getDriver());
			loginpage.getUrl();
			loginpage.userpass("visual_user", "");
			Thread.sleep(5000);
			loginpage.lgn();
			Assert.assertTrue(loginpage.errorMessage().contains(" Password is required"), " password is not empty");
		}
	
	@Test(description="Invalid username & Invalid Password", enabled=false)
	public void invalidUserInvalidPass() throws InterruptedException
	{
		loginpage = new SauceLoginPage(getDriver());
		loginpage.getUrl();
		loginpage.userpass("Nikhila", "Testuser123");
		Thread.sleep(5000);
		loginpage.lgn();
		Assert.assertTrue(loginpage.errorMessage().contains("Username and password do not match"),"username and password is matching with user in the service");
	}
	}
	
	


