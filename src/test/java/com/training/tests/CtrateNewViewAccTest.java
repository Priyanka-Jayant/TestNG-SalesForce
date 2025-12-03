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
import com.training.pages.CreateNewViewAccPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class CtrateNewViewAccTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	CreateAccountPage accountpage;
	CreateNewViewAccPage newviewpage;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			accountpage=new CreateAccountPage(driver);
			newviewpage=new CreateNewViewAccPage(driver);
			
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
		public void TC11_createnewviewaccount() throws Exception {
			testscreenshot="TC11_createnewviewaccount";
			//Thread.sleep(5000);
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			newviewpage.clickcreatenewview();
			newviewpage.getviewname("Pria AAA");
			newviewpage.viewuniqname("Pri");
			newviewpage.newviewsavebtn();
			String actualaccname=newviewpage.verifyaccname();
			String expectedaccname="Pria AA";
			Assert.assertTrue(actualaccname.contains(expectedaccname), "View name not matched");
			
}
		@Test
		public void TC12_editnewviewaccount() throws Exception {
			testscreenshot="TC12_editnewviewaccount";
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			newviewpage.drpdwnview();
			newviewpage.editbtn();
			newviewpage.getviewname("priyaaaa");
			newviewpage.drpdwnfltraccname();
			newviewpage.selectdrpdwnfltraoperator();
			newviewpage.entervalue("a");
			newviewpage.newviewsavebtn();			
			String actualaccname=newviewpage.verifyaccname();
			String expectedaccname="priyaaaa";
			Assert.assertTrue(actualaccname.equals(expectedaccname), "View name not matched");
		}
		
		
}
