package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.demo.config.ConfigReader;

public class SauceLoginPage extends BasePage {	
	//Locators+reusable methods+url+constructors
	protected static final String url = ConfigReader.get("saucedemo.url");
	private final By userna = By.id("user-name");
	private final By pwd = By.id("password");
	private final By login = By.id("login-button");
	private final By SuLoProduct = By.xpath("//span[text()='Products']");
	//private final By addtoCart = By.id("item_4_title_link");
	/*public void open() {
        driver.get(url);
		
	}*/
	
	public SauceLoginPage(WebDriver driver) {
		super(driver);
	}
	
	public void getUrl() {
		driver.get(url);
	}
	
	/*public void userName(String username)
	{
		driver.findElement(userna).sendKeys(username);
		//return username;
	}
	public void password(String passwrd)
	{
		driver.findElement(pwd).sendKeys(passwrd);
		return pwd;
	}*/
	
	/*public void userpass(String username, String passwrd)
	{
		driver.findElement(userna).sendKeys(username);
		driver.findElement(pwd).sendKeys(passwrd);
		
	}*/
	public void userpass(String username, String passwrd)
	{
			WebElement usern = driver.findElement(userna);
			usern .sendKeys(username);
		WebElement passw = driver.findElement(pwd);
		passw.sendKeys(passwrd);
		
	}
	public void lgn()
	{
		driver.findElement(login).click();
		
	}
	public boolean loginisEnabled() {
		return driver.findElement(login).isDisplayed();
	}
	
	public boolean loginisDisplayed() {
		return driver.findElement(login).isEnabled();
	}
	
	public boolean successloginproduct() {
		return driver.findElement(SuLoProduct).isDisplayed();
	}
	public void addtoCart()
	{
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	}
	public void clickAddtoCart()
	{
		driver.findElement(By.id("shopping_cart_container")).click();
	}
	public String errorMessage()
	{
		return driver.findElement(By.xpath("//div[@class=\"error-message-container error\"]")).getText();
		
	}
	public String cartpageVerify()
	{
		return driver.findElement(By.xpath("//span[text()=\"Your Cart\"]")).getText();
	}
	
}
