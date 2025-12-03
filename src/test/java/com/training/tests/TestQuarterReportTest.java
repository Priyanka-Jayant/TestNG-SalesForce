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
import com.training.pages.TestQuarterReportPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class TestQuarterReportTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
	TestQuarterReportPage testquarterpage;
	


		@BeforeClass		
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			optypage=new OptyPage(driver);
			testquarterpage=new TestQuarterReportPage(driver);
			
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
		public void TC19_Optyreport() {
			testscreenshot="TC19_Optyreport";
			homepage.clickplubtnforalltabs();
			optypage.clickoptytab();
			testquarterpage.clickdrpdwninclude();
			testquarterpage.clickdrpdwninterval();
			testquarterpage.clickrunreport();
			String actualpagename=testquarterpage.headernameoptyreportname();
			String expectedheadername="Opportunity Report";
			Assert.assertTrue(actualpagename.contains(expectedheadername), "No,Header is not matching");
		
			
		}
         
}
