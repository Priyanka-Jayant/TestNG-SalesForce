package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class LeadNewPage extends BasePage{

	public LeadNewPage(WebDriver driver) {
		super(driver);
	}
	
    @FindBy(xpath="//input[@value=' New '] ")
    WebElement leadsnew;
    
    @FindBy(id="name_lastlea2")
    WebElement leadlastname;
    
    @FindBy(id="lea3")
    WebElement leadcompanyname;
    
    @FindBy(xpath="//input[contains(@value,' Save ')]")
	WebElement savebtn;
    
    @FindBy(id="lea2_ilecell")
    WebElement verifyleadaccname;
    
    public void clickleadnew() {
    	waitforwebelement(leadsnew);
    	leadsnew.click();
    }
    
    public void getleadlastname(String strlastname) {
    	waitforwebelement(leadlastname);
    	leadlastname.clear();
    	leadlastname.sendKeys(strlastname);
    }
    
    public void getleadcomapnyname(String strcompanyname) {
    	waitforwebelement(leadcompanyname);
    	leadcompanyname.clear();
    	leadcompanyname.sendKeys(strcompanyname);
    }
    
    public void newleadsavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
    
    public String verifyleadacc() {
		waitforwebelement(verifyleadaccname);
		return verifyleadaccname.getText();	
	}

}
