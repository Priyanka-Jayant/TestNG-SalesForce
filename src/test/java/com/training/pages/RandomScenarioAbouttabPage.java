package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class RandomScenarioAbouttabPage extends BasePage{

	public RandomScenarioAbouttabPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id="home_Tab")
	WebElement hometab;
	
	@FindBy(xpath="//span[@class='pageType']//a[contains(text(),'Priyanka ABCD')]")
	//@FindBy(xpath="//span[@class='pageType']")
	WebElement hometabfullname;
	
	@FindBy(id="tailBreadcrumbNode")
	WebElement verifymyprofilename;
	
	@FindBy(id="userNavLabel")
	WebElement verifyusermenuname;
	
	
	public void clickHometab() {
		waitforwebelement(hometab);
		hometab.click();
	}
	
	public String verifyhomefullnamelink() {
		waitforwebelement(hometabfullname);
		return hometabfullname.getText();
	}
	
	public void clickfullnamelink() {
		waitforwebelement(hometabfullname);
		hometabfullname.click();
	}
	
	public String verifyusermenulastname() {
		waitforwebelement(verifyusermenuname);
		return verifyusermenuname.getText();
	}
	
	
}
