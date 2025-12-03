package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.ContactNewPage;
import com.training.pages.ContactNewViewPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.pages.OptyPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class ContactNewViewTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
	ContactNewPage contactnewpage;
	ContactNewViewPage contactnewviewpage;
	


		@BeforeClass		
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);			
			contactnewpage=new ContactNewPage(driver);
			contactnewviewpage=new ContactNewViewPage(driver);
			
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
		public void TC26_ContactNewView() {
			testscreenshot="TC26_ContactNewView";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			contactnewviewpage.clicknewviewbtn();
			contactnewviewpage.getcontactviewname("ACB");
			contactnewviewpage.getcontactviewuniqname("qwe");
			contactnewviewpage.contactsavebtn();
			String actual=contactnewviewpage.verifyaccname();
			String expected="ACB";
			Assert.assertTrue(actual.contains(expected), "View name not matched");				
		}
		
		@Test
		public void TC30_Contactnewviewerrormsg() {
			testscreenshot="TC30_Contactnewviewerrormsg";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			contactnewviewpage.clicknewviewbtn();
			contactnewviewpage.getcontactviewuniqname("qwe");
			contactnewviewpage.contactsavebtn();
			String actual=contactnewviewpage.validateerrormsg();
			String expected="Error: You must enter a value";
			Assert.assertTrue(actual.contains(expected));					
			
		}
		
		@Test
		public void TC31_Contactnewviewcancelbtn() {
			testscreenshot="TC31_Contactnewviewcancelbtn";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			contactnewviewpage.clicknewviewbtn();
			contactnewviewpage.getcontactviewname("bgh");
			contactnewviewpage.getcontactviewuniqname("hyt");
			contactnewviewpage.contactcancelbtn();
			boolean result=contactnewviewpage.verifyCancelBtn("bgh");
			Assert.assertTrue(result,"Cancel button did not work");	
		}
}
