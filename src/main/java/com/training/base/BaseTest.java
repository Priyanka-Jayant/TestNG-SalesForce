package com.training.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.training.salesforceutilities.SalesforcePropertiefile;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest{
	

	 WebDriver driver;
	 
	 protected SalesforcePropertiefile salesforceproperty=new SalesforcePropertiefile();
	
		public WebDriver launchapplication() {
			if(driver==null) {
			String browser=salesforceproperty.GetProperty("Browser");//reading file from the properties folder,through com.training.utilities
			
			if(browser.equalsIgnoreCase("chrome"))	{
			WebDriverManager.chromedriver().setup();
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--incognito");
			options.addArguments("--start-maximized");
			driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox")){
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			}	
			String url=salesforceproperty.GetProperty("url");
		    driver.get(url);		
		}
			return driver;
		}
		
		public void closeapplication() {
			if(driver!=null)
			{
				driver.quit();
				driver=null;
			}
		}
		
		public void resetState() {
		    try {
		        // Always go back to default content
		        driver.switchTo().defaultContent();
		    } catch (Exception e) {}

		    // Close any child windows left open
		    String parent = driver.getWindowHandle();
		    for (String win : driver.getWindowHandles()) {
		        if (!win.equals(parent)) {
		            driver.switchTo().window(win);
		            driver.close();
		        }
		    }
		    driver.switchTo().window(parent);

		    // Navigate to Home tab to start clean
		    driver.get("https://orgfarm-835fdf95e1-dev-ed.develop.my.salesforce.com/home/home.jsp");
		    
		    //loginpage.Enterintoemail(salesforceproperty.GetProperty("homepageurl"));
		}
	}
