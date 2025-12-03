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
import com.training.pages.CreateReportPage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.MergeAccountPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class CreateAccountTest extends BaseTest {
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	CreateAccountPage accountpage;
	CreateNewViewAccPage newviewpage;
	MergeAccountPage mergeaccpage;
	CreateReportPage reportpage;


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
		
		@BeforeMethod
		public void everybeforetest() {
		resetState();
		}
		
		@Test
		public void TC10_createaccount() throws Exception {
			testscreenshot="TC10_createaccount";
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			accountpage.clicknewaccbtn();
			accountpage.getaccname("Priyanka Jay");
			accountpage.gettype();
			accountpage.drpdwncustpriority();
			accountpage.accountsavebtn();
			String actualtext=accountpage.verifyacc();
			String expectedtext="Priyanka Jay";
			Assert.assertTrue(actualtext.contains(expectedtext),"Account name does not match!");
			
		}
		
		@Test
		public void TC11_createnewviewaccount() throws Exception {
			testscreenshot="TC11_createnewviewaccount";
			//Thread.sleep(5000);
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			newviewpage.clickcreatenewview();
			newviewpage.getviewname("PP1");
			newviewpage.viewuniqname("BJ1");
			newviewpage.newviewsavebtn();
			String actualaccname=newviewpage.verifyaccname();
			String expectedaccname="PP1";
			Assert.assertTrue(actualaccname.contains(expectedaccname), "View name not matched");
			
}
		@Test
		public void TC12_editnewviewaccount() throws Exception {
			testscreenshot="TC12_editnewviewaccount";
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			newviewpage.drpdwnview();
			newviewpage.editbtn();
			newviewpage.getviewname("JJ1");
			newviewpage.drpdwnfltraccname();
			newviewpage.selectdrpdwnfltraoperator();
			newviewpage.entervalue("a");
			newviewpage.newviewsavebtn();			
			String actualaccname=newviewpage.verifyaccname();
			String expectedaccname="JJ1";
			Assert.assertTrue(actualaccname.equals(expectedaccname), "View name not matched");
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
		
		@Test
		public void TC14_createreport() throws Exception {
			testscreenshot="TC14_createreport";
			homepage.clickplubtnforalltabs();
			accountpage.clickaccountstab();
			reportpage.clickacclastactivity();
			reportpage.clickreportoptions();
			reportpage.clickreportname("JJ1");
			reportpage.clickuniqreportname("JJ11");
			Thread.sleep(5000);
			reportpage.clicksavendrunreportbtn();			
			reportpage.clickclosedialogbox();
			String actualheader=reportpage.verifyreportname();
			String expectedheader="JJ1";
			Assert.assertTrue(actualheader.equals(expectedheader),"Report names are not matched!");
		}
}
