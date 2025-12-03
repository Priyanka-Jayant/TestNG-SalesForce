package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

import com.training.base.BaseTest;
import com.training.pages.DeveloperConsolePage;
import com.training.pages.HomePage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class DeveloperConsoleTest extends BaseTest{

	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	DeveloperConsolePage developerconsole;


		@BeforeClass
		public void launch() throws InterruptedException {
			driver=launchapplication();
			loginpage=new LoginPage(driver);
			screenshot=new SalesforceScreenshot();
			otppage=new OTPPage(driver);
			homepage=new HomePage(driver);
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
		
		@Test
		public void TC08_DeveloperConsole() throws Exception {
			testscreenshot="TC8_DeveloperConsole";
			homepage.clickDeveloperconsole();
			String expectedtittle="Developer Console";
			String actualtittle=developerconsole.clickdeveloperconsolewindow(expectedtittle);
			Assert.assertTrue(actualtittle.contains(expectedtittle),
			        "ERROR: Developer console window title mismatch!");
		}
	
}
