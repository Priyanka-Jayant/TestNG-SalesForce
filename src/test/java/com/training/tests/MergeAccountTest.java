package com.training.tests;

import org.openqa.selenium.WebDriver;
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
import com.training.pages.MergeAccountPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class MergeAccountTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	CreateAccountPage accountpage;
	CreateNewViewAccPage newviewpage;
	MergeAccountPage mergeaccpage;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
			accountpage=new CreateAccountPage(driver);
			newviewpage=new CreateNewViewAccPage(driver);
			mergeaccpage=new MergeAccountPage(driver);
			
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
	public void TC13_mergeaccount() throws Exception {
		testscreenshot="TC13_mergeaccount";
		homepage.clickplubtnforalltabs();
		accountpage.clickaccountstab();
		mergeaccpage.clickmergeacclink();
		mergeaccpage.clickfindacctextbox("Priyanka Jay");
		mergeaccpage.clickfindmergeacc();
		mergeaccpage.clickcheckbox1();
		mergeaccpage.clickcheckbox2();
		mergeaccpage.clickcheckbox3();
		mergeaccpage.clicknextmergebtn();
		mergeaccpage.clickmergebtn();
		//Thread.sleep(3000);
		//String actualaccname=mergeaccpage.verifymergeaccname();
		//String expectedaccname="Priyanka Jay";
		//Assert.assertTrue(actualaccname.contains(expectedaccname),"Account name does not match!");
		
	}
}
