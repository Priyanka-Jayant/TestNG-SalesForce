package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class OptyPipelinePage extends BasePage{

	public OptyPipelinePage(WebDriver driver) {
		super(driver);
	}
	
	By optypipelinelink = By.xpath("//a[contains(text(),'Opportunity Pipeline')]");
	
	@FindBy(xpath="//h1[text()='Opportunity Pipeline']")
	WebElement optypipelinepageheader;		
			
	
	public void clickoptypipeline() {
		clickElement(optypipelinelink);
	}
	
	public String verifyoptypipelinepageheader() {
		waitforwebelement(optypipelinepageheader);
		return optypipelinepageheader.getText();
	}
	
	

}
