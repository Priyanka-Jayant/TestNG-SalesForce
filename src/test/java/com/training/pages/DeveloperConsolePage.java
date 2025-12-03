package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.training.base.BasePage;

public class DeveloperConsolePage extends BasePage {

	public DeveloperConsolePage(WebDriver driver) {
		super(driver);
	}
	
	public String clickdeveloperconsolewindow(String strexpectedtittle) {
		String parent=driver.getWindowHandle();
		
		WebDriverWait wait = new WebDriverWait(driver, 15);
		 wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		 String capturedTitle = null;
		
		for(String dvlprwindow:driver.getWindowHandles()) {
			if(!dvlprwindow.equals(parent)) {
		driver.switchTo().window(dvlprwindow);
		wait.until(ExpectedConditions.titleContains(strexpectedtittle));
		capturedTitle = driver.getTitle();
		driver.close();
		break;
			}
		}
		driver.switchTo().window(parent);
	    return capturedTitle;
	}	
	}
