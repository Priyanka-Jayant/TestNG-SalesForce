package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.ContactNewPage;
import com.training.pages.ContactNewViewPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.NewOptyPage;
import com.training.pages.OTPPage;
import com.training.pages.OptyPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class ContactNewTest extends BaseTest{
	
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	OptyPage optypage;
	NewOptyPage newopty;
	ContactNewPage contactnewpage;
	ContactNewViewPage contactnewviewpage;


		@BeforeClass		
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			newopty=new NewOptyPage(driver);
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
		
		@BeforeMethod
		public void everybeforetest() {
		resetState();
		}

		@Test
		public void TC25_Createnewcontact() {
			testscreenshot="TC25_Createnewcontact";
			homepage.clickplubtnforalltabs();
			//contactnewpage.clicktabcontacts();
			contactnewpage.clicknewcontact();
			contactnewpage.ContactEdit("TT2");
			contactnewpage.clickAccWindowIcon();
			contactnewpage.clickconatctsavebtn();
			String actual=contactnewpage.verifycontactaccname();
			String expected="TT2";
			Assert.assertTrue(actual.equals(expected), "contact last name is name not matched");
			
		}
		
		@Test
		public void TC26_ContactNewView() {
			testscreenshot="TC26_ContactNewView";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			contactnewviewpage.clicknewviewbtn();
			contactnewviewpage.getcontactviewname("LL2");
			contactnewviewpage.getcontactviewuniqname("ll13");
			contactnewviewpage.contactsavebtn();
			String actual=contactnewviewpage.verifyaccname();
			String expected="LL2";
			Assert.assertTrue(actual.contains(expected), "View name not matched");				
		}
		
		@Test
		public void TC27_recentlycreatedcontact() {
			testscreenshot="TC27_recentlycreatedcontact";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			String actual=contactnewpage.clickrecentcretedrpdwn();
			String expected="Recently Created";
			Assert.assertTrue(actual.equals(expected), "Recently Created  not selected.");
		}
		
		@Test
		public void TC28_Mycontactsviewpage() {
			testscreenshot="TC28_Mycontactsviewpage";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			String actual=contactnewpage.selectdrpdwncontact();
			String expected="My Contacts";
			Assert.assertEquals(actual,expected, "My Contacts  not selected.");
		}
		
		@Test
		public void TC29_Viewcontact() {
			testscreenshot="TC29_Viewcontact";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			String actual=contactnewpage.selectrecentcontacttable();
			String expected=contactnewpage.verifyrcontactheader();
			Assert.assertEquals(actual, expected,"FAIL: The first recent contact row was NOT clicked correctly");			
		}
		
		@Test
		public void TC30_Contactnewviewerrormsg() {
			testscreenshot="TC30_Contactnewviewerrormsg";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicktabcontacts();
			contactnewviewpage.clicknewviewbtn();
			contactnewviewpage.getcontactviewuniqname("KK2");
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
			contactnewviewpage.getcontactviewname("NN2");
			contactnewviewpage.getcontactviewuniqname("M2");
			contactnewviewpage.contactcancelbtn();
			boolean result=contactnewviewpage.verifyCancelBtn("NN2");
			Assert.assertTrue(result,"Cancel button did not work");	
		}
			
		
		@Test
		public void TC32_Createnewcontactsavendnewbtn() {
			testscreenshot="TC32_Createnewcontactsavendnewbtn";
			homepage.clickplubtnforalltabs();
			contactnewpage.clicknewcontact();
			contactnewpage.ContactEdit("U8");
			contactnewpage.clickcontactsavendnewbtn();
			boolean result=contactnewpage.verifycontactsavendnewbtn("New Contact");
			Assert.assertTrue(result,"Fail:Both header name and lastname textfield not matched");	
		}
	
}
