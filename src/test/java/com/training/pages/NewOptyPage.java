package com.training.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class NewOptyPage extends BasePage{

	public NewOptyPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='new']")
	WebElement createnewaccopty;
	
	@FindBy(id="opp3")
	WebElement optyname;
	
	@FindBy(id="opp4_lkwgt")
	WebElement accwindowicon;
	
	@FindBy(id="resultsFrame")
	WebElement newwindowframe;
	
	@FindBy(xpath="//div[@class='pbBody']//table[@class='list']")
	WebElement optyaccwindowtable;
	
	@FindBy(id="opp9")
	WebElement createdate;
	
	@FindBy(id="datePicker")
	WebElement selectdate;
	
	@FindBy(id="calMonthPicker")
	WebElement selectmonth;
	
	@FindBy(id="calYearPicker")
	WebElement selectyear;
	
	@FindBy(xpath="//table[@id='datePickerCalendar']//td[text()='11']")
	WebElement pickdate;
	
	@FindBy(id="opp11")
	WebElement drpdwnstage;
	
	@FindBy(id="opp12")
	WebElement optypobability;
	
	@FindBy(id="opp6")
	WebElement drpdwnleadsrce;
	
	@FindBy(id="opp17")
	WebElement primarycmpgnsrc;
	
	@FindBy(xpath="//td[contains(text(),'No records found due to one of the following:')]")
	List<WebElement> noRecordMsg;
	
	@FindBy(xpath="//input[@value=' Save ']")
	WebElement optysave;
	
	@FindBy(className="pageDescription")
	WebElement verifyheader;
	
	
	
	public void clicknewoptyacc() {
		waitforwebelement(createnewaccopty);
		createnewaccopty.click();
	}
	
	public void clickoptyname(String stroptyname) {
		waitforwebelement(optyname);
		optyname.clear();
		optyname.sendKeys(stroptyname);
	}
	
	public void clickaccwindowicon() {
		handleLookupWindow(accwindowicon,newwindowframe,optyaccwindowtable,3,noRecordMsg);
		System.out.println("Account window selected");
	}

	public void selectcreatedate(String strmonth,String stryear) {
		waitforwebelement(createdate);
		createdate.click();
		
		waitforwebelement(selectdate);
		
		waitforwebelement(selectmonth);
		selectmonth.sendKeys(strmonth);
		selectmonth.getText();
		
		waitforwebelement(selectyear);
		selectyear.sendKeys(stryear);
		selectyear.getText();
		
		waitforwebelement(pickdate);
		pickdate.click();
		pickdate.getText();
		
	}
	
	public void selectprimarycampaignsrc(String strcampaignsrc) {
		waitforwebelement(primarycmpgnsrc);
		primarycmpgnsrc.sendKeys(strcampaignsrc);
		handleLookupWindow(accwindowicon,newwindowframe,optyaccwindowtable,2,noRecordMsg);
		System.out.println("Primary campaign source selected");
	}
	
	public void clickdrpdwnstage() {
		waitforwebelement(drpdwnstage);
		Select stage=new Select(drpdwnstage);
		stage.selectByValue("Id. Decision Makers");
	}
	
	public void clickoptypobability(String strprob) {
		waitforwebelement(optypobability);
		optypobability.clear();
		optypobability.sendKeys(strprob);
	}
	
	public void clickdrpdwnleadsrce() {
		waitforwebelement(drpdwnleadsrce);
		Select lead=new Select(drpdwnleadsrce);
		lead.selectByValue("Web");
	}
	
	public void clickoptysavebtn() {
		optysave.click();
	}
	
	public String verifyverifyheader() {
		waitforwebelement(verifyheader);
		return verifyheader.getText();
	}
	
	
	
}
