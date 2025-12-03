package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class CreateReportPage extends BasePage{

	public CreateReportPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//a[contains(text(),'Accounts with last activity > 30 days')]")
	WebElement acclastactivity;
	
	@FindBy(id="ext-gen20")
	WebElement dateDropdown;
	
	//@FindBy(xpath="//div[@class='x-combo-list-item' and text()='Created Date']")
	//WebElement option;
	
	By option = By.xpath("//div[@class='x-combo-list-item' and text()='Created Date']");
	
	//@FindBy(id="ext-gen153")
	//WebElement selectfromdateicon;
	By selectfromdateicon = By.id("ext-gen153");
	
	//@FindBy(xpath="//button[text()='Today']")
	//WebElement fromdatecalendertodaybtn;
	By fromdatecalendertodaybtn = By.xpath("//button[text()='Today']");
	
	//@FindBy(xpath="//button[text()='Save']")
	//WebElement savereportbtn;
	By savereportbtn = By.xpath("//button[text()='Save']");
	
	
	//@FindBy(xpath="//input[@name='reportName']")
	//WebElement reportname;
	By reportname = By.xpath("//input[@name='reportName']");
	
	//@FindBy(xpath="//input[@name='reportDevName']")
	//WebElement uniqreportname;
	By uniqreportname = By.xpath("//input[@name='reportDevName']");
	
	//@FindBy(id="dlgSaveAndRun")
	//WebElement savendrunreportbtn;
	By savendrunreportbtn = By.id("dlgSaveAndRun");
	
	//@FindBy(id="stateCountryPicklistWarningX")
	//WebElement closedialogbox;
	By closedialogbox = By.id("stateCountryPicklistWarningX");
	
	@FindBy(xpath="//h1[contains(@class,'noSecondHeader')]")
	WebElement verifyreportheader;
	
	
	public void clickacclastactivity() {
		waitforwebelement(acclastactivity);
		acclastactivity.click();
		clickdateDropdown();
		clickdateoption();
		clickselectfromdateicon();
		
	}
	
	public void clickdateDropdown() {
		waitforwebelement(dateDropdown);	
		dateDropdown.click();
	}
	
	public void clickdateoption() {
		clickElement(option);	
		//option.click();
	}
	
	public void clickselectfromdateicon() {
		clickElement(selectfromdateicon);	
		//selectfromdateicon.click();
	}
	
	public void clickreportoptions() {
		clickElement(fromdatecalendertodaybtn);	
		//fromdatecalendertodaybtn.click();
		clicksavereportbtn();
	}
	
	public void clicksavereportbtn() {
		clickElement(savereportbtn);	
		//savereportbtn.click();
	}
	
	public void clickreportname(String strreportname) {
		clickElement(reportname);	
		sendKeysToElement(reportname,strreportname);
		//reportname.click();
	}
	
	public void clickuniqreportname(String struniqname) {
		clickElement(uniqreportname);	
		sendKeysToElement(uniqreportname,struniqname);
		//uniqreportname.click();
	}
	
	public void clicksavendrunreportbtn() {
		clickElement(savendrunreportbtn);	
		//savendrunreportbtn.click();
	}	
	
	public void clickclosedialogbox() {
		clickElement(closedialogbox);	
		//closedialogbox.click();
	}
	public String verifyreportname() {
		waitforwebelement(verifyreportheader);
		return verifyreportheader.getText().trim();
	}
}
