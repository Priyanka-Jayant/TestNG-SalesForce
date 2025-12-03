package com.training.pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

import junit.framework.Assert;

public class MySettingPage extends BasePage{

	public MySettingPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="PersonalInfo_font")
	WebElement persnlink;
	
	@FindBy(id="LoginHistory_font")
	WebElement loginhistorylink;
	
	@FindBy(className="pShowMore")
	WebElement downloadhistory;
	
	@FindBy(id="DisplayAndLayout_font")
	WebElement displaynlayout;
	
	@FindBy(id="CustomizeTabs_font")
	WebElement cutomizetab;
	
	@FindBy(id="p4")
	WebElement customapp;
	
	@FindBy(id="duel_select_1")
	WebElement drpdwnselectedtabs;
	
	@FindBy(id="duel_select_0")
	WebElement drpdwnavailabletabs;
	
	@FindBy(xpath="//img[@alt='Remove']")
	WebElement downarrowbtn;
	
	@FindBy(xpath="//img[@alt='Add']")
	WebElement addarrowbtn;
	
	//@FindBy(id="duel_select_0")
	//WebElement reporttab;
	
	@FindBy(xpath="//img[@class='rightArrowIcon']")
	WebElement addicon;
	
	@FindBy(xpath="//input[@title='Save']")
	WebElement savebtn;
	
	@FindBy(id="EmailSetup_font")
	WebElement emaillink;
	
	@FindBy(id="EmailSettings_font")
	WebElement emailsetting;
	
	@FindBy(id="sender_name")
	WebElement emailname;
	
	@FindBy(id="sender_email")
	WebElement mailid;
	
	@FindBy(id="auto_bcc1")
	WebElement bccradiobtn;
	
	@FindBy(xpath="//input[@name='save']")
	WebElement emailsavebtn;
	
	@FindBy(id="CalendarAndReminders_font")
	WebElement calenderreminder;
	
	@FindBy(id="Reminders_font")
	WebElement activityremind;
	
	@FindBy(id="testbtn")
	WebElement testreminderbtn;
	

	
	public void clickpersonal() {
		waitforwebelement(persnlink);
		persnlink.click();
		clickloginhistory();
		clickdownloadhostory();
	}
	
	public void clickloginhistory() {
		waitforwebelement(loginhistorylink);
		loginhistorylink.click();
	}
	
	public void clickdownloadhostory() {
		waitforwebelement(downloadhistory);
		downloadhistory.click();
	}
	
	public void clickdisplaylayout() {
		waitforwebelement(displaynlayout);
		displaynlayout.click();
		clickcutomizetab();
		clickdrpdwncutomapp();
		selecttabs("Reports");
		clickaddicon();
		clicksavebtn();
		
	}
	
	public void clickcutomizetab() {
		waitforwebelement(cutomizetab);
		cutomizetab.click();
	}
	
	public void clickdrpdwncutomapp() {
		waitforwebelement(customapp);
		Select customvalue=new Select(customapp);
		customvalue.selectByValue("02udL00000OEJzr");		
	}
	
	/*public void clickavailabeltabs() {
		waitforwebelement(reporttab);
		Select reporTtab=new Select(reporttab);
		reporTtab.selectByValue("report");
	}*/
	
	public void selecttabs(String tabName) {
		ensureTabAndClickDown(tabName,drpdwnselectedtabs,drpdwnavailabletabs,addarrowbtn,downarrowbtn);
	}
	
	public void clickaddicon() {
		waitforwebelement(addicon);
		addicon.click();
	}
	
	public void clicksavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
	
	public void clickemaillink() {
		waitforwebelement(emaillink);
		emaillink.click();
	}
	
	public void clikmailsetting() {
		waitforwebelement(emailsetting);
		emailsetting.click();
	}
	
	public void clickmailname(String strmailname) {
		waitforwebelement(emailname);
		emailname.sendKeys(strmailname);
	}
	
	public void clickmail(String strmailid) {
		waitforwebelement(mailid);
		mailid.sendKeys(strmailid);
	}
	
	public void clickbccradiobtn() {
		waitforwebelement(bccradiobtn);
		bccradiobtn.click();
	}
	
	public void clickemailsave() {
		waitforwebelement(emailsavebtn);
		emailsavebtn.click();
	}
	
	public void clickcalenderremindeer() {
		waitforwebelement(calenderreminder);
		calenderreminder.click();
		clickactivityremind();
		clicktestreminderbtn();
	}
	
	public void clickactivityremind() {
		waitforwebelement(activityremind);
		activityremind.click();
	}	
	public void clicktestreminderbtn() {
		waitforwebelement(testreminderbtn);
		testreminderbtn.click();
		}
	
	public void verifyReminderPopup(String tittle) {
	    String parentWindow = driver.getWindowHandle();

	    Set<String> allWindows = driver.getWindowHandles();
	    for (String win : allWindows) {
	        if (!win.equals(parentWindow)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }
   
	    String popupTitle = driver.getTitle();
	    Assert.assertTrue(popupTitle.contains(tittle));	    
	}
	}
	
	

