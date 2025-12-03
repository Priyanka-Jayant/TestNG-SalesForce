package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.pages.OptyPage;
import com.training.pages.OptyStuckPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class OptyStuckTest extends BaseTest{
	
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
	OptyStuckPage optystuckpage;
	


		@BeforeClass		
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			optystuckpage=new OptyStuckPage(driver);
			
			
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
		public void TC18_Optypipelinereport() {
			testscreenshot="TC18_Optypipelinereport";
			homepage.clickplubtnforalltabs();
			optypage.clickoptytab();
			optystuckpage.clickoptypipeline();
			String actualpagename=optystuckpage.verifyoptypipelinepageheader();
			String expectedpagename="Stuck Opportunities";
			Assert.assertTrue(actualpagename.contains(expectedpagename),"Opty stuckopty page header name does not match!");
		}
}


