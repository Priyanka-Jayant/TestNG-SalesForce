package com.training.tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.DeveloperConsolePage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.MyProfilePage;
import com.training.pages.MySettingPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class HomeTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	MyProfilePage myprofilepage;
	MySettingPage mysettingpage;
	DeveloperConsolePage developerconsole;

		@BeforeClass
		public void launch() throws Exception {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			myprofilepage=new MyProfilePage(driver);
			mysettingpage=new MySettingPage(driver);
			developerconsole=new DeveloperConsolePage(driver);
			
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
		public void TC05_UserMenuDropdown() throws Exception {
			testscreenshot="TC5_UserMenuDropdown";
			//homepage.getusermenuoptions();
			List<String> actual = homepage.getusermenuoptions();
			String[] expected = {
			        "My Profile",
			        "My Settings",
			        "Developer Console",
			        "Switch to Lightning Experience",
			        "Logout"
			};

			for (String option : expected) {
			    Assert.assertTrue(actual.contains(option),
			            "Dropdown missing option: " + option);
			}
		}
		
		@Test	
		public void TC06_myProfile() throws Exception {
			testscreenshot="TC6_myProfile";
			homepage.clickmyprofile();
			myprofilepage.clickeditcontact();
			myprofilepage.switchtoaboutabframe();
			myprofilepage.clickabouttab();
			
			myprofilepage.updateLastname("Jayant");
			myprofilepage.abouttabclicksave();
			myprofilepage.switchtodefault();
			String actual=myprofilepage.verifylastname();
			String expected="Priyanka Jayant";
			Assert.assertEquals(actual, expected,"FAIL:Lastname not mathced");
	//-------------------------Postlink---------------------------------------------------------//		
			myprofilepage.clickpostlink();
			myprofilepage.switchtopostframe();
			myprofilepage.texttopost("Hello world!!");
			myprofilepage.switchtodefault();
			myprofilepage.sharebtn();
	//--------------------------Filelink-------------------------------------------------------//	
			Thread.sleep(2000);
			myprofilepage.filelinkclick();
			Thread.sleep(3000);
			myprofilepage.clickuploadfile();	
			myprofilepage.waitForVisibility(By.id("chatterFile"));
			myprofilepage.clickchoosefile("D:\\Selenium\\textfile.txt");
			Thread.sleep(2000);
			myprofilepage.sharebtn();			
	//-------------------------Uploadprofilepicture-------------------------------------------------------//
			String beforephoto=myprofilepage.getPhotoSrc();
			Thread.sleep(2000);
			myprofilepage.changeprofilephoto();	
			Thread.sleep(2000);
			myprofilepage.profilephotoframe();
			Thread.sleep(2000);
			myprofilepage.choosephotofromsystem("D:\\Selenium\\photo.jpg");
			myprofilepage.uploadsavebtn();
			Thread.sleep(2000);
			myprofilepage.croppingimage(50,30);
			myprofilepage.lastsavebtnforprofilephoto();
			myprofilepage.switchtodefault();
			Thread.sleep(5000);
			String afterphoto=myprofilepage.getPhotoSrc();
			Assert.assertNotEquals(beforephoto, afterphoto,"Profile photo updated failed ");
		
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
		
		@Test
		public void TC08_DeveloperConsole() throws Exception {
			testscreenshot="TC8_DeveloperConsole";
			homepage.clickDeveloperconsole();
			String expectedtittle="Developer Console";
			String actualtittle=developerconsole.clickdeveloperconsolewindow(expectedtittle);
			Assert.assertTrue(actualtittle.contains(expectedtittle),
			        "ERROR: Developer console window title mismatch!");
		}
		
		@Test
		public void TC09_Logout() throws Exception {
			testscreenshot="TC9_Logout";
			homepage.drpdownusermenu();
			//homepage.TC9clicklogout();
			String urlname=homepage.TC9clicklogout();
			String expectedurl="salesforce.com";
			Assert.assertTrue(urlname.contains(expectedurl), "does not contain the expected text!");
		}
		
	
}
