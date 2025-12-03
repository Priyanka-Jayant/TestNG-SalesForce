package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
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

public class RandomScenarioAbouttabTest extends BaseTest{
	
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
		
		@BeforeMethod
		public void everybeforetest() {
		resetState();
		}
		
		
		@Test
		public void TC33_Randomscenarioabouttab() {
			testscreenshot="TC33_Randomscenarioabouttab";
			randomscenario.clickHometab();
			String actual=randomscenario.verifyhomefullnamelink();
			randomscenario.clickfullnamelink();
			String expected=myprofilepage.verifylastname();
			Assert.assertEquals(actual, expected,"Fail:Did not matched");
		}
		
		@Test
		public void TC34_Randomscenarioeditlastname() {
			testscreenshot="TC34_Randomscenarioeditlastname";
			randomscenario.clickHometab();
			randomscenario.clickfullnamelink();
			myprofilepage.clickeditcontact();
			myprofilepage.switchtoaboutabframe();
			myprofilepage.clickabouttab();
			
			myprofilepage.updateLastname("ABCD");
			myprofilepage.abouttabclicksave();
			myprofilepage.switchtodefault();
			String actual=myprofilepage.verifylastname();
			String expected="Priyanka ABCD";
			Assert.assertEquals(actual, expected,"FAIL:Lastname not mathced");
			String actualusermenuname=randomscenario.verifyusermenulastname();
			Assert.assertEquals(actualusermenuname, expected,"FAIL:Lastname not mathced");	
		}
		
		@Test
		public void TC35_Randomscenarioremovetab() {
			testscreenshot="TC35_Randomscenarioremovetab";
			homepage.clickplubtnforalltabs();
			removetabpage.clickCustomizeMyTabs();
			removetabpage.selecttab();
			removetabpage.clicksavebtn();
			//homepage.drpdownusermenu();
			homepage.logout();
			loginpage.Enterintoemail(salesforceproperty.GetProperty("username"));
			loginpage.Enterintopassword(salesforceproperty.GetProperty("password"));
			loginpage.loginbtn();
			boolean result=removetabpage.isliabrarytabremoved();
			Assert.assertTrue(result,"Fail:Library tab is not removed!");	
			
		}
		
		@Test
		public void TC36_Randomscenarioblockcalenderevent() {
			testscreenshot="TC36_Randomscenarioblockcalenderevent";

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
