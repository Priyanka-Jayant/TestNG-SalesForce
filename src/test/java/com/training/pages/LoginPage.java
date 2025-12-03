package com.training.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.training.base.BasePage;

public class LoginPage extends BasePage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id="username")
	WebElement username;
	
	@FindBy(xpath="//input[@class='r4 fl mr8']")
	WebElement remberme;
	
	@FindBy(id="password")
	WebElement pwd;
	
	@FindBy(id="Login")
	WebElement loginbtn;
	
	@FindBy(id="error")
	WebElement errormsg;
	
	@FindBy(id="idcard-identity")
	WebElement savedusername;
	
	@FindBy(id="rememberUn")
	WebElement remembermeagain;
	
	@FindBy(id="forgot_password_link")
	WebElement forgotpwdlink;
	
	@FindBy(id="un")
	WebElement forgotpwdpagetxtbox;
	
	public void Enterintoemail(String strusername) {
		waitforwebelement(username);
		username.sendKeys(strusername);
	}
	public void Enterintopassword(String strpwd) {
		waitforwebelement(pwd);
		pwd.sendKeys(strpwd);
	}
	
	public void loginbtn() {
		loginbtn.click();
	}
	
	public String validateerrormsg() {
		String errormessage=errormsg.getText();
		return errormessage;
	}
	
	public void checkremmber() {
		remberme.click();
	}
	
	
	public String savedusername() {
		waitforwebelement(savedusername);
		return savedusername.getText();
    }
	
	public void checkremember() {
		Assert.assertTrue(remembermeagain.isSelected(), "Check box is not checked!!!");
	}
	
	public void forgotpwdclick() {
		forgotpwdlink.click();
	}
	
	public void forgotpwdpagedisplayed() {
	 waitforwebelement(forgotpwdpagetxtbox);
	 Assert.assertTrue(forgotpwdpagetxtbox.isDisplayed(),"The forgot password page is not displayed");
		
}
	}

	


