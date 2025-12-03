package com.training.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class ContactNewPage extends BasePage{

	public ContactNewPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='listRelatedObject contactBlock title']")
	WebElement TabContacts;
	
	@FindBy(id="hotlist_mode")
	WebElement recentcretedrpdwn;
	
	@FindBy(id="fcf")
	WebElement drpdwncontact;
	
	@FindBy(xpath="//input[@value=' New ']")
	WebElement contactnew;
	
	@FindBy(xpath="//div[@class='hotListElement']")
	WebElement recentcontacttable;
	
	@FindBy(xpath="//h2[@class='pageDescription']")
	WebElement contactheader;
		
	@FindBy(id="name_lastcon2")
	WebElement contaclastname;
	
	@FindBy(id="con4_lkwgt")
	WebElement contactlookupicon;
	
	@FindBy(xpath="//td[contains(text(),'No records found due to one of the following:')]")
	List<WebElement> noRecordMsg;
	
	@FindBy(id="resultsFrame")
	WebElement contactlookupframe;
	
	@FindBy(xpath="//div[@class='pbBody']//table[@class='list']")
	WebElement contactlookupTable;
			
	@FindBy(xpath="//input[@value=' Save ']")
    WebElement savecontactbtn;
	
	@FindBy(xpath="//input[@value='Save & New']")
    WebElement contactsavendnewbtn;
	
	//@FindBy(xpath="//h2[contains(text(),' New Contact')]")
   // WebElement verifyheadername;
	
	
	@FindBy(id="con2_ilecell")
    WebElement verifycontactaccname;
	
	@FindBy(xpath="//select[contains(@id,'listSelect')]")
	WebElement verifymyconatactspage;
	
	public void clicktabcontacts() {
		waitforwebelement(TabContacts);
		TabContacts.click();
	}
	
	public void clicknewcontact() {
		clicktabcontacts();
		waitforwebelement(contactnew);
		contactnew.click();
	}
	
	public void ContactEdit(String strlastname) {
		waitforwebelement(contaclastname);
		contaclastname.clear();
		contaclastname.sendKeys(strlastname);
		clickAccWindowIcon();
	}
	
	public void clickAccWindowIcon() {
	    handleLookupWindow(contactlookupicon, contactlookupframe, contactlookupTable,4,noRecordMsg);
	}
	
	public void clickconatctsavebtn() {
		waitforwebelement(savecontactbtn);
		savecontactbtn.click();
	}
	
	public String verifycontactaccname() {
		waitforwebelement(verifycontactaccname);
		return verifycontactaccname.getText();
	}
	
	public String clickrecentcretedrpdwn()
	{
		waitforwebelement(recentcretedrpdwn);
		Select recentlycreate=new Select(recentcretedrpdwn);
		recentlycreate.selectByValue("2");
		return recentlycreate.getFirstSelectedOption().getText();
	}
	
	public String selectdrpdwncontact() {
		waitforwebelement(drpdwncontact);
		Select contacts=new Select(drpdwncontact);
		//contacts.selectByVisibleText("My Contacts");	
		return contacts.getFirstSelectedOption().getText().trim();
	}
	
	/*public String verifymyconatctpage() {
	    waitforwebelement(verifymyconatactspage);
		Select sel = new Select(verifymyconatactspage);
		return sel.getFirstSelectedOption().getText();
		
	}*/
	
	public String selectrecentcontacttable() {
		waitforwebelement(recentcontacttable);
		WebElement secondrow=recentcontacttable.findElement(By.xpath(".//tbody/tr[2]//th/a"));
		
		 String beforeclick= secondrow.getText().trim();	
		 secondrow.click();
		 return beforeclick;
	}
	
	public String verifyrcontactheader() {
		waitforwebelement(contactheader);
		return contactheader.getText().trim();
	}
	
	public void clickcontactsavendnewbtn() {
		waitforwebelement(contactsavendnewbtn);
		contactsavendnewbtn.click();
	}
	
	public boolean verifycontactsavendnewbtn(String strheadername) {
		waitforwebelement(contactheader);
		waitforwebelement(contaclastname);
		 String actualHeader = contactheader.getText().trim();
		String lastNameValue = contaclastname.getAttribute("value").trim();
		
		if((actualHeader).contains(strheadername)&&lastNameValue.isEmpty()) {
			return true;
		}
		return false;
		
		}
	
}
