package com.training.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class ContactNewViewPage extends BasePage{

	public ContactNewViewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="fcf")
	WebElement drpdwncontact;
	
	@FindBy(xpath="//a[contains(text(),'Create New View')]")
	WebElement contactnewview;
	
	@FindBy(xpath="//input[contains(@name,'fname')]")
	WebElement contactviewname;
	
	@FindBy(xpath="//div[@class='errorMsg']")
	WebElement errormsg;
	
	@FindBy(id="devname")
	WebElement contactviewuniqname;
	
	@FindBy(xpath="//input[contains(@value,' Save ')]")
	WebElement contactsavebtn;
	
	@FindBy(xpath="//input[@value='Cancel']")
	WebElement cancelbtn;
	
	@FindBy(xpath="//select[@id='fcf']/option")
	List <WebElement> allViews ;
	
	@FindBy(xpath="//select[contains(@id,'listSelect')]")
	WebElement verifyfname;
	
	public void clicknewviewbtn() {
		waitforwebelement(contactnewview);
		contactnewview.click();
	}
	
	public void getcontactviewname(String strviewname) {
		waitforwebelement(contactviewname);
		contactviewname.clear();
		contactviewname.sendKeys(strviewname);
	}
	
	public void getcontactviewuniqname(String strviewuniqname) {
		waitforwebelement(contactviewuniqname);
		contactviewuniqname.clear();
		contactviewuniqname.sendKeys(strviewuniqname);
	}
	
	public void contactsavebtn() {
		waitforwebelement(contactsavebtn);
		contactsavebtn.click();
	}
	
	public void contactcancelbtn() {
		waitforwebelement(cancelbtn);
		cancelbtn.click();
	}
	
	public String verifyaccname() {
		waitforwebelement(verifyfname);
		Select sel = new Select(verifyfname);
		return sel.getFirstSelectedOption().getText();
	}
	
	public String validateerrormsg() {
		String errormessage=errormsg.getText();
		return errormessage;
	}
	
	public boolean verifyCancelBtn(String expectedname) {	
	waitforwebelement(drpdwncontact);    
	    Select sel = new Select(drpdwncontact);
	    List<WebElement> allOptions = sel.getOptions();

	    for (WebElement option : allOptions) {
	        if (option.getText().trim().equals(expectedname)) {
	            return false; 
	        }
	    }
	    return true; 
	}

}
