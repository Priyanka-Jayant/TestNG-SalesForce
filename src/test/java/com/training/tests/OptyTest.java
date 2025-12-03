package com.training.tests;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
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
import com.training.pages.OptyPipelinePage;
import com.training.pages.OptyStuckPage;
import com.training.pages.TestQuarterReportPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class OptyTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
	NewOptyPage newopty;
	OptyPipelinePage optypipelinereport;
	OptyStuckPage optystuckpage;
	TestQuarterReportPage testquarterpage;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			optypage=new OptyPage(driver);
			newopty=new NewOptyPage(driver);
			optypipelinereport=new OptyPipelinePage(driver);
			optystuckpage=new OptyStuckPage(driver);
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
		
		@BeforeMethod
		public void everybeforetest() {
		resetState();
		}
		
		@Test
		public void TC15_Opportunitiestab() throws Exception {
			testscreenshot="TC15_Opportunitiestab";			
			homepage.clickplubtnforalltabs();
			optypage.clickoptytab();		
			List<String> actual = optypage.clickdrpdwnopty();
			String[] expected = {
			        "All Opportunities",
			        "Closing Next Month",
			        "Closing This Month",
			        "My Opportunities",
			        "New Last Week",
			        "New This Week",
			        "Opportunity Pipeline",
			        "Private",
			        "Recently Viewed Opportunities",
			        "Won"
			};

			for (String option : expected) {
			    Assert.assertTrue(actual.contains(option),
			            "Dropdown missing option: " + option);
			}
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
			String actualpagename=newopty.verifyverifyheader();
			String expectedpagename="Priya Jay";
			Assert.assertTrue(actualpagename.contains(expectedpagename),"New opportunity page header name does not match!");
			
}
		
		@Test
		public void TC17_Optypipelinereport() {
			testscreenshot="TC17_Optypipelinereport";
			homepage.clickplubtnforalltabs();
			optypage.clickoptytab();
			optypipelinereport.clickoptypipeline();
			String actualpagename=optypipelinereport.verifyoptypipelinepageheader();
			String expectedpagename="Opportunity Pipeline";
			Assert.assertTrue(actualpagename.contains(expectedpagename),"Opty pipeline page header name does not match!");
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
