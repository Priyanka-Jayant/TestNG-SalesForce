package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class CreateAccountPage extends BasePage{

	public CreateAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//img[@alt='Accounts']")
	WebElement accountstab;
			
	@FindBy(xpath="//input[@name='new']")
	WebElement createnewacc;
	
	@FindBy(id="acc2")
	WebElement accountname;
	
	@FindBy(id="acc6")
	WebElement drpdwntype;
	
	@FindBy(id="00NdL00001gKcy7")
	WebElement custpriority;
	
	@FindBy(xpath="//input[contains(@value,' Save ')]")
	WebElement savebtn;
	
	@FindBy(id="acc2_ileinner")
	WebElement verifyaccname;
	
	
	public void clickaccountstab() {
		waitforwebelement(accountstab);
		accountstab.click();
	}
	
	public void clicknewaccbtn() {
		waitforwebelement(createnewacc);
		createnewacc.click();
	}
	
	public void getaccname(String straccname) {
		waitforwebelement(accountname);
		accountname.sendKeys(straccname);
	}
	
	public void gettype() {
		waitforwebelement(drpdwntype);
		Select type=new Select(drpdwntype);
		type.selectByValue("Technology Partner");		
	}
	
	public void drpdwncustpriority() {
		waitforwebelement(custpriority);
		Select type=new Select(custpriority);
		type.selectByValue("High");		
	}
	
	public void accountsavebtn() {
		waitforwebelement(savebtn);
		savebtn.click();
	}
	
	public String verifyacc() {
		waitforwebelement(verifyaccname);
		return verifyaccname.getText();	
	}
	
	

}
