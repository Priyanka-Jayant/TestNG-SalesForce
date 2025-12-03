package com.training.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);		
	}
	
	@FindBy(id="userNavButton")
	WebElement userDropdown;
		
	@FindBy(id="userNav-menuItems")
	List<WebElement> usernemuoptions;
	
	@FindBy(xpath="//div[@id='userNav-menuItems']//a")
	List<WebElement> usermenulinks;
	
	@FindBy(xpath="//a[@title='My Profile']")
	WebElement myprfl;
	
	@FindBy(xpath="//a[contains(text(),'My Settings')]")
	WebElement mysetting;
	
	@FindBy(xpath="//a[contains(text(),'Developer Console')]")
	WebElement developerconsole;
	
	@FindBy(id="AllTab_Tab")
	WebElement plusicon;
	
	@FindBy(xpath="//a[contains(text(),'Logout')]")
	WebElement logoutclick;
	
			
	public void drpdownusermenu() {
		waitforwebelement(userDropdown);
		userDropdown.click();
	}
	
	/*public void getusermenuoptions() {
		waitforwebelement(userDropdown);
		userDropdown.click();
		waitforwebelement(usernemuoptions);
		for(WebElement link:usermenulinks) {
		System.out.println(link.getText());
		}
	}*/
	
	public List<String> getusermenuoptions() {
	    waitforwebelement(userDropdown);
	    userDropdown.click();
	    waitforwebelement(usermenulinks.get(0));
	    List<String> optionsText = new ArrayList<>();
	    for (WebElement option : usermenulinks) {
	        optionsText.add(option.getText().trim());
	    }
	    return optionsText;
	}
			
	public void logout() {
		drpdownusermenu();
		waitforwebelement(logoutclick);
		logoutclick.click();
	}
	
	public String TC9clicklogout() {
		waitforwebelement(logoutclick);
		logoutclick.click();		 
		return driver.getCurrentUrl();	
}
		
	public void clickmyprofile() {
		waitforwebelement(userDropdown);
		userDropdown.click();
		waitforwebelement(myprfl);
		myprfl.click();
	}	
	
	public void clickmysetting() {
		waitforwebelement(userDropdown);
		userDropdown.click();
		waitforwebelement(mysetting);
		mysetting.click();
		
	}
	
	public void clickDeveloperconsole() {
		waitforwebelement(userDropdown);
		userDropdown.click();
		waitforwebelement(developerconsole);
		developerconsole.click();		
	}
	
	public void clickplubtnforalltabs() {
		waitforwebelement(plusicon);
		plusicon.click();
	}
	
	
}
