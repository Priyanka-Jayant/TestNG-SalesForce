package com.training.tests;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.HomePage;
import com.training.pages.LeadNewPage;
import com.training.pages.LeadsTabPage;
import com.training.pages.LoginPage;
import com.training.pages.OTPPage;
import com.training.salesforceutilities.SalesforceScreenshot;

public class LeadsTabTest extends BaseTest{
	LoginPage loginpage;	
	WebDriver driver;
	String testscreenshot;
	SalesforceScreenshot screenshot;
	OTPPage otppage;
	HomePage homepage;
	LeadsTabPage leadspage;
	LeadNewPage leadnewpage;
		
	@BeforeClass		
	public void launch() throws InterruptedException {
		driver=launchapplication();
		loginpage=new LoginPage(driver);
		screenshot=new SalesforceScreenshot();
		otppage=new OTPPage(driver);
		homepage=new HomePage(driver);	
		leadspage=new LeadsTabPage(driver);
		leadnewpage=new LeadNewPage(driver);
		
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
	public void TC20_LeadsTab() {
		testscreenshot="TC20_LeadsTab";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		String actualpagename=leadspage.verifyleadspageheader();
		String expectedpagename="Leads";
		Assert.assertTrue((actualpagename).contains(expectedpagename), "Page name is not matched!!");
	}
	
	@Test
	public void TC21_Getleadsdrpdwnviewoptions() {
		testscreenshot="TC21_Getleadsdrpdwnviewoptions";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		//leadspage.clickdrpdwnview();
		List<String> actual = leadspage.clickdrpdwnview();
		String[] expected = {
		        "All Open Leads",
		        "My Unread Leads",
		        "Recently Viewed Leads",
		        "Today's Leads",
		        "View - Custom 1",
		        "View - Custom 2"
		};

		for (String option : expected) {
		    Assert.assertTrue(actual.contains(option),
		            "Dropdown missing option: " + option);
		}
	}
	
	@Test
	public void TC22_Todayslead() throws InterruptedException {
		testscreenshot="TC22_Todayslead";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		leadspage.selecttodaysleaddrpdwn();
		//homepage.drpdownusermenu();
		homepage.logout();
		loginpage.Enterintoemail(salesforceproperty.GetProperty("username"));
		loginpage.Enterintopassword(salesforceproperty.GetProperty("password"));
		loginpage.loginbtn();
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		String actual=leadspage.selecttodaysleaddrpdwn();
		String expected=leadspage.verifyleaddrpdwfirstvalue();
		Assert.assertEquals(actual, expected);
		
	}
	
	@Test
	public void TC23_TodaysLeadswork() {
		testscreenshot="TC23_TodaysLeadswork";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		leadspage.selecttodaysleaddrpdwn();
		leadspage.clickgobutton();
		String actual=leadspage.verifytodayspagename();
		String expected="Today's Leads";
		Assert.assertTrue((actual).contains(expected),"No its not todays leads page");
	}
	
	@Test
	public void TC24_NewLeads() {
		testscreenshot="TC24_NewLeads";
		homepage.clickplubtnforalltabs();
		leadspage.clickleadstab();
		leadnewpage.clickleadnew();
		leadnewpage.getleadlastname("DD2");
		leadnewpage.getleadcomapnyname("CC2");
		leadnewpage.newleadsavebtn();
		String actual=leadnewpage.verifyleadacc();
		String expected="DD2";
		Assert.assertTrue(actual.equals(expected), "Lead last is name not matched");
				
	}
}
