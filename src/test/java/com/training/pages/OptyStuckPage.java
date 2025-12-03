package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class OptyStuckPage extends BasePage{

	public OptyStuckPage(WebDriver driver) {
		super(driver);
	}
		By optystucklink = By.xpath("//a[contains(text(),'Stuck Opportunities')]");
		
		@FindBy(xpath="//h1[text()='Stuck Opportunities']")
		WebElement optystuckpageheader;		
				
		
		public void clickoptypipeline() {
			clickElement(optystucklink);
		}
		
		public String verifyoptypipelinepageheader() {
			waitforwebelement(optystuckpageheader);
			return optystuckpageheader.getText();
		}
		
		

	}
