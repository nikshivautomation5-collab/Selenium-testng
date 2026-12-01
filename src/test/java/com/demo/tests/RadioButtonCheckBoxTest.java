package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.AlertsPage;
import com.demo.pages.BasePage;
import com.demo.pages.RadioButtonCheckBoxPage;
import com.demo.pages.SauceLoginPage;

public class RadioButtonCheckBoxTest extends BaseTest {
	
	private BasePage basepage;
	private RadioButtonCheckBoxPage radiobtn;
	
	@BeforeMethod(alwaysRun=true)
	public void initPages()
	{
		basepage = new BasePage(getDriver());
		radiobtn = new RadioButtonCheckBoxPage(getDriver());
	}
	
	@Test(description="number of radio buttons and clicking one", enabled = false)
public void rad() throws InterruptedException
{
		radiobtn.openUrl();
		Thread.sleep(2000);
		//Assert.assertEquals(racheck.listradiobtn(), 3, "The no of radio buttons are not matching");
		//racheck.listradiobtn();
		
		//System.out.println(racheck.listradiobtn();
		System.out.println(radiobtn.radiobtnsize());
		Assert.assertEquals(radiobtn.radiobtnsize(),3,"The radio button size is incorrect");
		radiobtn.radiobtnselection("radio3");
		Assert.assertTrue(radiobtn.isSelected("radio3"),"The radio button 3 is not selected");
		Assert.assertFalse(radiobtn.isSelected("radio2"), "The radio button 2 is selected");
		Assert.assertFalse(radiobtn.isSelected("radio1"), "The radio button 1 is selected");
}
	@Test(description="returning the value of radio btn", enabled = true)
	public void selectedRadioBtn() throws InterruptedException
	{
		radiobtn.openUrl();
		Thread.sleep(2000);
		radiobtn.radiobtnselection("radio2");
		System.out.println(radiobtn.getRadioBtnValue());
	}
}
