package com.training.salesforceutilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class SalesforceScreenshot {
public void takescreenshot(WebDriver driver,String testscreenshot) {
		
		TakesScreenshot Screenshot=((TakesScreenshot)driver);
		File srcfile=Screenshot.getScreenshotAs(OutputType.FILE);
		
		String filepath="salesforcescreenshots\\automationscreenshot_"+testscreenshot+".png";
		File destfile=new File(filepath);
		try {
			FileUtils.copyFile(srcfile, destfile);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

}

