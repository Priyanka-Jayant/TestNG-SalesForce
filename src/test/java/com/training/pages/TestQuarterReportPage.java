package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class TestQuarterReportPage extends BasePage{

	public TestQuarterReportPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//select[@id='quarter_q']")
	WebElement drpdwninterval;
	
	@FindBy(xpath="//select[@id='open']")
	WebElement drpdwninclude;
	
	@FindBy(xpath="//input[@value='Run Report']")
	WebElement runreport;
	
	@FindBy(xpath="//h1[text()='Opportunity Report']")
	WebElement headeroptyreportname;
	
	public void clickdrpdwninterval() {
		waitforwebelement(drpdwninterval);
		Select interval=new Select(drpdwninterval);
		interval.selectByValue("current");
	}
	
	public void clickdrpdwninclude() {
		waitforwebelement(drpdwninclude);
		Select include=new Select(drpdwninclude);
		include.selectByValue("closed");
	}
	
	public void clickrunreport() {
		waitforwebelement(runreport);
		runreport.click();		
	}
	
	public String headernameoptyreportname() {
		waitforwebelement(headeroptyreportname);
		return headeroptyreportname.getText();
	}
	
	

}
