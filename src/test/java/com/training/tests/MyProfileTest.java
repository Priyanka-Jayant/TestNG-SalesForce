package com.training.tests;

import org.openqa.selenium.By;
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
import com.training.pages.MyProfilePage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class MyProfileTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	MyProfilePage myprofilepage;
	
		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			myprofilepage=new MyProfilePage(driver);
			 
			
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
		

}
