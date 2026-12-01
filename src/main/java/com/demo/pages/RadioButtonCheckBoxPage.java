package com.demo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.demo.config.ConfigReader;

public class RadioButtonCheckBoxPage extends BasePage {
	protected static final String url = ConfigReader.get("rahulshetty.radio.check.url");
	private final By listofRadioBtn = By.xpath("//input[@name='radioButton']");
	private final By checkboxes = By.cssSelector("input[type='checkbox']");
	
	public RadioButtonCheckBoxPage(WebDriver driver) {
		super(driver);
		
	}
public void openUrl()
{
	driver.get(url);
}
	
	
	/*public void listradiobtn()
	{
		//int noofradiobtns = driver.findElements(listofRadioBtn).size();
		//return noofradiobtns;
		
		List<WebElement> radiobtns = driver.findElements(listofRadioBtn);
		
		System.out.println(radiobtns.size());
		
		//method 1
		for(WebElement radiobutton : radiobtns)
		{
			if(radiobutton.getAttribute("value").equals("radio2"))
			{
				radiobutton.click();
				break;
			}
		}
		
		
		//method 2 using index and clicking
		radiobtns.get(1).click();
		
	}*/

public int radiobtnsize()
{
	return driver.findElements(listofRadioBtn).size();
}
	

public RadioButtonCheckBoxPage radiobtnselection(String value)
	{
		driver.findElement(By.xpath("//input[@value='" + value +"']")).click();
		return this;
	}

public boolean isSelected(String value)
{
	return driver.findElement(By.xpath("//input[@value='" + value +"']")).isSelected();
}
//if any of the radio button is selected it returns the String value else(if no radio button is selected) it returns null
public String getRadioBtnValue() {
	for(WebElement radio : driver.findElements(listofRadioBtn))
	{
		if(radio.isSelected())
			return radio.getDomProperty("value");
	}
	return null;
}


// 2. CHECKBOXES   (Option1, Option2, Option3; each is independent)
//    Selenium has no check()/uncheck(): look at isSelected(), click only when needed.
// =====================================================================
public int countCheckboxes() {
    return driver.findElements(checkboxes).size();
}

private WebElement option(int number) {
    return driver.findElement(By.id("checkBoxOption" + number));
}

public RadioButtonCheckBoxPage checkOption(int number) {
    WebElement box = option(number);
    if (!box.isSelected()) {
        box.click();
    }
    return this;
}

public RadioButtonCheckBoxPage uncheckOption(int number) {
    WebElement box = option(number);
    if (box.isSelected()) {
        box.click();
    }
    return this;
}

public boolean isOptionChecked(int number) {
    return option(number).isSelected();
}

public RadioButtonCheckBoxPage checkAllOptions() {
    for (int number = 1; number <= countCheckboxes(); number++) {
        checkOption(number);
    }
    return this;
}

public RadioButtonCheckBoxPage uncheckAllOptions() {
    for (int number = 1; number <= countCheckboxes(); number++) {
        uncheckOption(number);
    }
    return this;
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

}
