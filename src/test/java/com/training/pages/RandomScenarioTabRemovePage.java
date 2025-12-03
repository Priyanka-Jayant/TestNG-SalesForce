package com.training.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class RandomScenarioTabRemovePage extends BasePage{

	public RandomScenarioTabRemovePage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@value='Customize My Tabs']")
	WebElement customizebtn;
	
	@FindBy(id="duel_select_1")
	WebElement drpdwnselectedtabs;
	
	@FindBy(id="duel_select_0")
	WebElement drpdwnavailabletabs;
	
	@FindBy(xpath="//img[@alt='Remove']")
	WebElement downarrowbtn;
	
	@FindBy(xpath="//img[@alt='Add']")
	WebElement addarrowbtn;
	
	@FindBy(xpath="//input[@value=' Save ']")
	WebElement savebtn;
	
	@FindBy(xpath="//a[@title='Libraries Tab']")
	List<WebElement> verifyremovetab;
	
	
	public void clickCustomizeMyTabs() {
		waitforwebelement(customizebtn);
		customizebtn.click();
	}
	
	public void clickdownarrowbtn() {
		waitforwebelement(downarrowbtn);
		downarrowbtn.click();
	}
	
	/*	public void ensureTabAndClickDown(String tabName) {
			waitforwebelement(drpdwnselectedtabs);
		    Select selected = new Select(drpdwnselectedtabs);                  //checking in selectedtab dropdown
		    List<WebElement> selectedOptions = selected.getOptions();
		
		    for (WebElement option : selectedOptions) {
		        if (option.getText().trim().equals(tabName)) {	            
		            option.click();
		            clickdownarrowbtn();
		            return;
		        }
		    }
		       waitforwebelement(drpdwnavailabletabs);
		    	Select availabletabs = new Select(drpdwnavailabletabs);
			    List<WebElement> availabletabsOptions = availabletabs.getOptions();
			    WebElement addtab=null;
			    
			    for (WebElement tab : availabletabsOptions) {
			        if (tab.getText().trim().equals(tabName)) {
			        	addtab=tab;
			        	break;
			        }			    
		    }
			    addtab.click();
			    addarrowbtn.click();
			    
			    waitforwebelement(drpdwnselectedtabs);
			    Select updatedselected = new Select(drpdwnselectedtabs);                  //checking in selectedtab dropdown
			    List<WebElement> updatedselectedOptions = updatedselected.getOptions();   
			    for (WebElement opt : updatedselectedOptions) {
			        if (opt.getText().trim().equals(tabName)) {
			        	opt.click();
			            clickdownarrowbtn();
			            return;
			        }
			    	}
			    
	}*/
	
	public void selecttab() {
		
		ensureTabAndClickDown("Libraries",drpdwnselectedtabs,drpdwnavailabletabs,addarrowbtn,downarrowbtn);
		System.out.println("Tab is liabrraies");
	}
	
	public void clicksavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
	
	public boolean isliabrarytabremoved() {
     return verifyremovetab.isEmpty();
	
	}
	

}
