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
import com.training.pages.MySettingPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class MySettingTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	MySettingPage mysettingpage;
	


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			mysettingpage=new MySettingPage(driver);
			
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
		public void TC07_MySetting() throws Exception {
			testscreenshot="TC7_MySetting";
			homepage.clickmysetting();
			mysettingpage.clickpersonal();
			mysettingpage.clickdisplaylayout();
			mysettingpage.clickemaillink();
			mysettingpage.clikmailsetting();
			mysettingpage.clickmailname("Priyanka Jayant");
			mysettingpage.clickmail("Priyakaraysadtechie@gmail.com");
			mysettingpage.clickbccradiobtn();
			mysettingpage.clickemailsave();
			mysettingpage.clickcalenderremindeer();
			mysettingpage.verifyReminderPopup("Reminder");
			
		}
}
