package com.training.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class LeadsTabPage extends BasePage{

	public LeadsTabPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='listRelatedObject leadBlock title']")
	WebElement tableads;
	
	@FindBy(xpath="//h1[text()='Leads']")
	WebElement leadspageheader;
	
	@FindBy(id="fcf")
	WebElement drpdwmleads;
	
	@FindBy(xpath="//input[@value=' Go! ']")
	WebElement gobtn;
	
	@FindBy(xpath="//select[contains(@id,'listSelect')]")
	WebElement verifytodaysleadpage;
	
	public void clickleadstab() {
		waitforwebelement(tableads);
		tableads.click();
	}
	
	public String verifyleadspageheader() {
		waitforwebelement(leadspageheader);
		return leadspageheader.getText();
	}
	
	public List<String> clickdrpdwnview() {
	    waitforwebelement(drpdwmleads);

	    Select leads = new Select(drpdwmleads);
	    
	    List<String> optionsText = new ArrayList<>();
	    for (WebElement option : leads.getOptions()) {
	        optionsText.add(option.getText().trim());
	    }
	    return optionsText;
	}
	
	public String selecttodaysleaddrpdwn() {
		waitforwebelement(drpdwmleads);
		Select leads=new Select(drpdwmleads);
		leads.selectByVisibleText("Today's Leads");
		String beforelogout=leads.getFirstSelectedOption().getText();
		return beforelogout;
	}
	
	public String verifyleaddrpdwfirstvalue() {
		waitforwebelement(drpdwmleads);
		Select leads1=new Select(drpdwmleads);
		String afterlogin=leads1.getFirstSelectedOption().getText();
		return afterlogin;
	}
	
	public void clickgobutton() {
		waitforwebelement(gobtn);
		gobtn.click();
	}
	
	public String verifytodayspagename() {
		waitforwebelement(verifytodaysleadpage);
		Select sel = new Select(verifytodaysleadpage);
		return sel.getFirstSelectedOption().getText();
	}

}
