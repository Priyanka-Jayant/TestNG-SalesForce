package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.CreateAccountPage;
import com.training.pages.CreateReportPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class CreateReportTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	CreateAccountPage accountpage;
	CreateReportPage reportpage;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			accountpage=new CreateAccountPage(driver);
			reportpage=new CreateReportPage(driver);
			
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
		public void TC14_createreport() throws Exception {
			testscreenshot="TC14_createreport";
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			reportpage.clickacclastactivity();
			reportpage.clickreportoptions();
			reportpage.clickreportname("AAbbc21");
			reportpage.clickuniqreportname("ABbc21");
			Thread.sleep(5000);
			reportpage.clicksavendrunreportbtn();			
			reportpage.clickclosedialogbox();
			String actualheader=reportpage.verifyreportname();
			String expectedheader="AAbbc21";
			Assert.assertTrue(actualheader.equals(expectedheader),"Report names are not matched!");
		}
}
