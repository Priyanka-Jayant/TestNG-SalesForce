package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.NewOptyPage;
import com.training.pages.OTPPage;
import com.training.pages.OptyPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class NewOptyTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
    NewOptyPage newopty;

		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			optypage=new OptyPage(driver);
			newopty=new NewOptyPage(driver);
			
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
		public void TC16_newOpportunitiestab() throws Exception {
			testscreenshot="TC16_newOpportunitiestab";
			
			homepage.clickplubtnforalltabs();
			optypage.clickoptytab();
			
			newopty.clicknewoptyacc();
			
			newopty.clickoptyname("Priya Jay");
			
			newopty.clickaccwindowicon();
			
			newopty.selectcreatedate("November", "2025");
			newopty.selectprimarycampaignsrc("user");
			newopty.clickdrpdwnstage();
			newopty.clickoptypobability("20");
			newopty.clickdrpdwnleadsrce();
			newopty.clickoptysavebtn();
			
}
		}
