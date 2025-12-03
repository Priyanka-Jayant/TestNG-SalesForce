package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class MergeAccountPage extends BasePage{

	public MergeAccountPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//a[contains(text(),'Merge Accounts')]")
	WebElement mergeacclink;
	
	@FindBy(id="srch")
	WebElement searchname;
	
	@FindBy(xpath="//input[contains(@value,'Find Accounts')]")
	WebElement findacc;
	
	@FindBy(id="cid0")
	WebElement chkbox1;
	
	@FindBy(id="cid1")
	WebElement chkbox2;
	
	@FindBy(id="cid2")
	WebElement chkbox3;
	
	
	@FindBy(xpath="//input[contains(@name,'goNext')]")
	WebElement nextmergebtn;
	
	@FindBy(xpath="//input[@value=' Merge ']")
	WebElement mergeaccbtn;
	
	//@FindBy(xpath="//h2[contains(@class,'topName')]")
	//WebElement verifyaccname;
	
	public void clickmergeacclink() {
		waitforwebelement(mergeacclink);
		mergeacclink.click();
	}	
	
		public void clickfindacctextbox(String strentername) {
			waitforwebelement(searchname);
			searchname.clear();
			searchname.sendKeys(strentername);
	}
		
		public void clickfindmergeacc() {
			waitforwebelement(findacc);
			findacc.click();
		}	
		
		public void clickcheckbox1() {
			waitforwebelement(chkbox1);
			if(!chkbox1.isSelected())
			chkbox1.click();
		}	
	
		public void clickcheckbox2() {
			waitforwebelement(chkbox2);
			if(!chkbox2.isSelected())
			chkbox2.click();
		}	
		
		public void clickcheckbox3() {
			waitforwebelement(chkbox3);
			if(chkbox3.isSelected())
			chkbox3.click();
		}
		
		public void clicknextmergebtn() {
			waitforwebelement(nextmergebtn);			
			nextmergebtn.click();
		}
		
		public void clickmergebtn() throws Exception {
			waitforwebelement(mergeaccbtn);			
			mergeaccbtn.click();
			Thread.sleep(2000);
			driver.switchTo().alert().accept();
		}
	/*	public String verifymergeaccname() {
			waitforwebelement(verifyaccname);
			return verifyaccname.getText().trim();
			
		}*/
}
