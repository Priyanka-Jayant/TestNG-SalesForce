package com.training.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.training.base.BasePage;

public class BlockingCalenderPage extends BasePage{

	public BlockingCalenderPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[contains(@href,'/00U/c?md3')]")	
	WebElement hometabfullname;
	
	@FindBy(xpath="//h1[@class='pageType']")	
	WebElement usernameheader;
	
	@FindBy(xpath="//tbody[@id='calTableBody']//a[contains(text(),'9:00 PM')]")
	WebElement selectTime;
	
	@FindBy(xpath="//tbody[@id='calTableBody']//a[contains(text(),'4:00 PM')]")
	WebElement selectTimeforreccurence;
	
	@FindBy(id="evt5")	
	WebElement subjectField;
	
	@FindBy(xpath="//img[@alt='Subject Combo (New Window)']")	
	WebElement subcombo;
	
	@FindBy(xpath="//a[contains(text(),'Other')]")	
	WebElement combobox;
	
	@FindBy(name="EndDateTime_time")	
	WebElement txtboxtimepicker;
	
	@FindBy(id="simpleTimePicker")	
	WebElement drpdwntimepicker;
	
	@FindBy(id="IsRecurrence")	
	WebElement checkboxrecurrence;
	
	@FindBy(id="rectypeftw")	
	WebElement Weeklyradiobtn;
	
	@FindBy(id="16")	
	WebElement selectweekday;
	
	@FindBy(xpath="//input[(@id='RecurrenceEndDateOnly')]")	
	WebElement endDateField;
	
	@FindBy(xpath="//input[@value=' Save ']")
	WebElement savebtn;
	
	@FindBy(xpath="//img[@alt='Month View']")	
	WebElement monthviewbtn;	
	
	@FindBy(xpath="//h1[contains(text(),'Calendar for Priyanka ABCD')]")
	WebElement verifyheadername;
	
	@FindBy(xpath="//td[contains(@class,'calToday')]//a[contains(text(),'Other')]")	
	List<WebElement> calenderevent;
	
	@FindBy(xpath="//div[@class='multiLineEventBlock dragContentPointer']")
	List<WebElement> events;   
	
	
	
	public void clickhometabfullname() {
		waitforwebelement(hometabfullname);
		hometabfullname.click();
	}
	
	public String verifyusernameheader() {
		waitforwebelement(usernameheader);
		return usernameheader.getText();
	}
	
	public void selectandclickontime() {
		waitforwebelement(selectTime);
		selectTime.click();
	}
	
	public void clicksubjectField() {
		waitforwebelement(subjectField);
		subjectField.click();
	}
	
	public void clicksubcombo() {
		handlesubjectcomboWindow(subcombo,combobox);		
	}
	
	public void clicktxtboxendtimfield() {
		waitforwebelement(txtboxtimepicker);
		txtboxtimepicker.click();
	}
	
	public void clicktimepicker(String strtime) {
		waitforwebelement(drpdwntimepicker);
		List<WebElement>times=drpdwntimepicker.findElements(By.className("simpleHour"));	  
		String expectedtimetopick=strtime;
		for(WebElement time:times) {
			if(time.getText().equals(expectedtimetopick)) {
				time.click();
				break;
			}
		}
	}
	
	public void clicksavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
	
/*	public boolean verifyheadername(String strheadername) {
		waitforwebelement(verifyheadername);
		if(verifyheadername.getText().contains(strheadername)) {
			return true;
		}
		return false;
	}*/
	
	public boolean isOtherEventDisplayedAndClickable(String strsubcombobox) {

	    for (WebElement event : events) {
	        String eventText = event.getText().trim();

	        if (eventText.equalsIgnoreCase(strsubcombobox)) {
	            boolean visible = event.isDisplayed();
	            boolean clickable = event.isEnabled();
	            return visible && clickable;
	        }
	    }
	    return false; 
	}
	
	public void clickcheckboxrecurrence() {
		waitforwebelement(checkboxrecurrence);
		checkboxrecurrence.click();
	}
	
	public void clickWeeklyradiobtn() {
		waitforwebelement(Weeklyradiobtn);
		Weeklyradiobtn.click();
	}
	
	public void clickmonthviewbtn() {
	waitforwebelementtolocate(verifyheadername,10);
		waitforwebelement(monthviewbtn);
		monthviewbtn.click();
	}
		
	public void clickselectweekday() {
		
		//waitforwebelement(selectweekday);
		//if(!selectweekday.click()) {
		//selectweekday.click();
		//}
		LocalDate date2Weeks = LocalDate.now().plusWeeks(2);
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formattedDate = date2Weeks.format(formatter);
		waitforwebelement(endDateField);
		endDateField.clear();
		endDateField.sendKeys(formattedDate);

	}
	
	public boolean isOtherEventDisplayedForToday(String streventname) {
		
		for(WebElement calevent : calenderevent) {
			String text = calevent.getText().trim();
			if(text.equalsIgnoreCase(streventname)) {
				return true;
			}
			}
		return false;
		}
	    
	
}
