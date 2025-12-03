package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class OTPPage extends BasePage{
WebDriver driver;

    public OTPPage(WebDriver driver) {
		super(driver);		
	}

@FindBy(id="save")
WebElement verifybtn;

public void clickverify() {
	waitforwebelement(verifybtn);
	verifybtn.click();
}



}
