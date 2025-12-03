package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class LoginTest extends BaseTest {
	
LoginPage loginpage;	
WebDriver driver;
String testscreenshot;
SalesforceScreenshot screenshot;
OTPPage otppage;
HomePage homepage;


	@BeforeMethod
	public void launch() throws Exception {
		driver=launchapplication();
		loginpage=new LoginPage(driver);
		screenshot=new SalesforceScreenshot();
		otppage=new OTPPage(driver);
		homepage=new HomePage(driver);
		
		
		
	}
	@AfterMethod
	public void teardown() {
		screenshot.takescreenshot(driver, testscreenshot);
		closeapplication();
	}
			
	@Test
	public void TC01_Clearpwd()
	{
		testscreenshot="TC1_Clearpwd";
		loginpage.Enterintoemail("priyankaraysadtechie619@agentforce.com");
		loginpage.Enterintopassword("");
		
		loginpage.loginbtn();
		String error=loginpage.validateerrormsg();
		String expectederrormsg="Error: Please enter your password.";
		Assert.assertEquals(error, expectederrormsg);
				
	}
	
	@Test
	public void TC02_loginwithvalidinputs() throws Exception {
		testscreenshot="TC2_loginwithvalidinputs";
		//loginpage.Enterintoemail("priyankaraysadtechie619@agentforce.com");
		//loginpage.Enterintopassword("Bhat@2022");
		loginpage.Enterintoemail(salesforceproperty.GetProperty("username"));
		loginpage.Enterintopassword(salesforceproperty.GetProperty("password"));
		loginpage.loginbtn();
		Thread.sleep(20000);
		otppage.clickverify();
	}
	
	@Test
	public void TC03_checkremembermebox() throws InterruptedException {
		testscreenshot="TC3_checkremembermebox";
		loginpage.Enterintoemail("priyankaraysadtechie619@agentforce.com");
		loginpage.checkremmber();
		loginpage.Enterintopassword("Bhat@2022");
		loginpage.loginbtn();
		Thread.sleep(20000);
		otppage.clickverify();
		homepage.drpdownusermenu();
		homepage.logout();
		String savedname=loginpage.savedusername();
		String expectedname="priyankaraysadtechie619@agentforce.com";
		Assert.assertEquals(savedname, expectedname);
		loginpage.checkremember();
		
		
	}
	@Test
	public void TC04A_forgotpwd() {
		testscreenshot="TC4A_forgotpwd";
		loginpage.forgotpwdclick();
		loginpage.forgotpwdpagedisplayed();
		
	}
	
	@Test
	public void TC04B_invalidcredentials() {
		testscreenshot="TC4B_invalidcredentials";
		loginpage.Enterintoemail("123");
		loginpage.Enterintopassword("22131");
		loginpage.loginbtn();
		String error=loginpage.validateerrormsg();
		String expectederrormsg="Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
		Assert.assertEquals(error, expectederrormsg);
	}
	
}
