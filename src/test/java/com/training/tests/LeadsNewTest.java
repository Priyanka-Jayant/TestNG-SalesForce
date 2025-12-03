package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LeadNewPage;
import com.training.pages.LeadsTabPage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class LeadsNewTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	LeadsTabPage leadspage;
	LeadNewPage leadnewpage;
		
	@BeforeClass		
	public void launch() throws InterruptedException {
		driver=launchapplication();
		loginpage=new LoginPage(driver);
		screenshot=new SalesforceScreenshot();
		otppage=new OTPPage(driver);
		homepage=new HomePage(driver);	
		leadspage=new LeadsTabPage(driver);
		leadnewpage=new LeadNewPage(driver);
		
		loginpage.Enterintoemail(salesforceproperty.GetProperty("username"));
		loginpage.Enterintopassword(salesforceproperty.GetProperty("password"));
		loginpage.loginbtn();
		Thread.sleep(20000);
		otppage.clickverify();
		
	}
	@AfterClass
	public void teardown() {
		screenshot.takescreenshot(driver, testscreenshot);
		closeapplication();
		}
	@Test
	public void TC24_NewLeads() {
		testscreenshot="TC24_NewLeads";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		leadnewpage.clickleadnew();
		leadnewpage.getleadlastname("XYZ");
		leadnewpage.getleadcomapnyname("LMN");
		leadnewpage.newleadsavebtn();
		String actual=leadnewpage.verifyleadacc();
		String expected="XYZ";
		Assert.assertTrue(actual.equals(expected), "Lead last is name not matched");
				
	}
}
