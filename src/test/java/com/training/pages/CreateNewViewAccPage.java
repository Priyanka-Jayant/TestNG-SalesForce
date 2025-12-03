package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class CreateNewViewAccPage extends BasePage{

	public CreateNewViewAccPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id="fcf")
	WebElement drpdwnviewname;
	
	@FindBy(xpath="//a[contains(text(),'Edit')]")
	WebElement editlink;
	
	@FindBy(id="fcol1")
	WebElement drpdwnaccname;
	
	@FindBy(id="fop1")
	WebElement drpdwnfltroperator;
	
	@FindBy(id="fval1")
	WebElement fltrvalue;
		
	@FindBy(xpath="//a[contains(text(),'Create New View')]")
	WebElement createnewview;
	
	@FindBy(xpath="//input[contains(@name,'fname')]")
	WebElement viewname;
	
	@FindBy(id="devname")
	WebElement viewuniqname;
	
	@FindBy(xpath="//input[contains(@value,' Save ')]")
	WebElement savebtn;
	
	@FindBy(xpath="//select[contains(@id,'listSelect')]")
	WebElement verifyfname;
	
	public void clickcreatenewview() {
		waitforwebelement(createnewview);
		createnewview.click();
	}
	
	public void getviewname(String strname) {
		waitforwebelement(viewname);
		viewname.sendKeys(strname);
	}
	
	public void viewuniqname(String struniqname)
	{
		waitforwebelement(viewuniqname);
		viewuniqname.sendKeys(struniqname);
	}
	
	public void newviewsavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
	
	public String verifyaccname() {
		waitforwebelement(verifyfname);
		Select sel = new Select(verifyfname);
		return sel.getFirstSelectedOption().getText();
	}
	
	public void drpdwnview() {
		waitforwebelement(drpdwnviewname);
		Select opt=new Select(drpdwnviewname);
		opt.selectByValue("00BdL00000sHMmb");
	}
	
	public void editbtn() {
		waitforwebelement(editlink);
		editlink.click();
	}
	
	public void drpdwnfltraccname() {
		waitforwebelement(drpdwnaccname);
		Select accname=new Select(drpdwnaccname);
		accname.selectByValue("ACCOUNT.NAME");
	}
	
	public void selectdrpdwnfltraoperator() {
		waitforwebelement(drpdwnfltroperator);
		Select op=new Select(drpdwnfltroperator);
		op.selectByValue("c");
	}
	
	public void entervalue(String strvalue) {
		waitforwebelement(fltrvalue);
		fltrvalue.clear();
		fltrvalue.sendKeys(strvalue);
	}
	
}
