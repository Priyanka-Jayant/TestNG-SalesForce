package com.training.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class OptyPage extends BasePage{

	public OptyPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//img[@alt='Opportunities']")
	WebElement optytab;
	
	@FindBy(id="fcf")
	WebElement drpdwnopty;
	
	public void clickoptytab()
	{
		waitforwebelement(optytab);
		optytab.click();
	}
	
	public List<String> clickdrpdwnopty()
	{
		waitforwebelement(drpdwnopty);
		Select option=new Select(drpdwnopty);
		
		List<String>drpdwnvalue=new ArrayList<>();
		for(WebElement options:option.getOptions()) {
			drpdwnvalue.add(options.getText().trim());
	    }
	    return drpdwnvalue;
	}
	
}
