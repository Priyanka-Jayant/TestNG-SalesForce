package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.BlockingCalenderPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.MyProfilePage;
import com.training.pages.OTPPage;
import com.training.pages.RandomScenarioAbouttabPage;
import com.training.pages.RandomScenarioTabRemovePage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class BlockingCalenderTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	MyProfilePage myprofilepage;
	RandomScenarioAbouttabPage randomscenario;
	RandomScenarioTabRemovePage removetabpage;
	BlockingCalenderPage blockcalender;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			myprofilepage=new MyProfilePage(driver);
			randomscenario=new RandomScenarioAbouttabPage(driver);
			removetabpage=new RandomScenarioTabRemovePage(driver);
			blockcalender=new BlockingCalenderPage(driver);
			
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
		public void TC36_Randomscenarioblockcalenderevent() {
			testscreenshot="TC35_Randomscenarioremovetab";

			blockcalender.clickhometabfullname();
			String usernameheader=blockcalender.verifyusernameheader();
			String expectedname="Calendar for Priyanka ABCD - Day View";
			Assert.assertEquals(usernameheader, expectedname,"FAIL:Names are not mathced");
			
			blockcalender.selectandclickontime();
			blockcalender.clicksubjectField();
			blockcalender.clicksubcombo();
			blockcalender.clicktxtboxendtimfield();
			blockcalender.clicktimepicker("9:00 PM");
			blockcalender.clicksavebtn();
			boolean result=blockcalender.isOtherEventDisplayedAndClickable("Other");
			Assert.assertTrue(result, "Fail: 'Other' event is present but not clickable");
			
		}
		
		@Test
		public void TC37_Randomscenarioweeklyrecurrence() {
			testscreenshot="TC37_Randomscenarioweeklyrecurrence";
			blockcalender.clickhometabfullname();
			String usernameheader=blockcalender.verifyusernameheader();
			String expectedname="Calendar for Priyanka ABCD - Day View";
			Assert.assertEquals(usernameheader, expectedname,"FAIL:Names are not mathced");			
			blockcalender.selectandclickontime();
			blockcalender.clicksubjectField();
			blockcalender.clicksubcombo();
			blockcalender.clicktxtboxendtimfield();
			blockcalender.clicktimepicker("11:00 PM");
			blockcalender.clickcheckboxrecurrence();
			blockcalender.clickWeeklyradiobtn();		
			blockcalender.clickselectweekday();	
			blockcalender.clicksavebtn();
			blockcalender.clickmonthviewbtn();
			boolean result=blockcalender.isOtherEventDisplayedForToday("Other");
			Assert.assertTrue(result, "Fail: 'Other' event is present but not clickable");
		}
}
