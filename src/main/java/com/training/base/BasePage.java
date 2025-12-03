package com.training.base;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	protected WebDriver driver;
	public BasePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void waitforwebelement(WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,15);
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitforwebelementtolocate(WebElement element, int seconds) {
	    WebDriverWait wait = new WebDriverWait(driver, seconds);
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	public void waitForVisibility(By locator) {
	    WebDriverWait wait = new WebDriverWait(driver, 15);
	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public WebElement waitForClickable(WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, 20);
	    return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void switchToFrame(WebElement frameElement) {
		WebDriverWait wait=new WebDriverWait(driver,15);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
    }
	
	
	public void waitforwebelementtobelocate(WebElement element)
	{
		 WebDriverWait wait = new WebDriverWait(driver,15);
		    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	// Generic method to find an element with wait
	public WebElement findElement(By locator) {                                             
		WebDriverWait wait = new WebDriverWait(driver,15);
         return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
	public void numberOfWindowsToBe(int num) {    
	WebDriverWait wait=new WebDriverWait(driver,20);
	wait.until(ExpectedConditions.numberOfWindowsToBe(num));
	}
	// Generic click method with retry for stale element
	public void clickElement(By locator) {
	    int attempts = 0;
	    while(attempts < 3) {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, 15);
	            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
	            element.click();
	            break;
	        } catch (StaleElementReferenceException e) {
	            attempts++;
	        }
	    }
	}
	
	public void sendKeysToElement(By locator, String text) {
        int attempts = 0;
        while(attempts < 3) {
            try {
                WebElement element = findElement(locator);
                element.clear();
                element.sendKeys(text);
                break;
            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }
    }
	
	public void handleLookupWindow(WebElement lookupIcon, WebElement frame, WebElement table, int rowNum, List<WebElement> noRecordMsg ) {

		WebDriverWait wait=new WebDriverWait(driver,20);
	    wait.until(ExpectedConditions.elementToBeClickable(lookupIcon)).click();

	    String parent = driver.getWindowHandle();

	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }

	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
	    
	    if (noRecordMsg.size()>0) {
		    System.out.println("YES, we found 'No records message'.");
		} else {

	    wait.until(ExpectedConditions.visibilityOf(table));

	    WebElement row = table.findElement(By.xpath(".//tbody/tr[" + rowNum + "]"));
	    WebElement link = row.findElement(By.xpath(".//th/a"));

	    wait.until(ExpectedConditions.elementToBeClickable(link)).click();
		}
	    driver.switchTo().window(parent);
	    driver.switchTo().defaultContent();
		
	}
	
	public void handlesubjectcomboWindow(WebElement lookupIcon, WebElement childwindow) {
		
		WebDriverWait wait=new WebDriverWait(driver,20);
	    wait.until(ExpectedConditions.elementToBeClickable(lookupIcon)).click();

	    String parent = driver.getWindowHandle();

	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }

	    WebElement childwindowoption = wait.until(ExpectedConditions.elementToBeClickable(childwindow));
	    wait.until(ExpectedConditions.elementToBeClickable(childwindowoption)).click();
	    
	    wait.until(ExpectedConditions.numberOfWindowsToBe(1));
	    driver.switchTo().window(parent);	   
	}
	
	
	public void ensureTabAndClickDown(String tabName,WebElement drpdwnselectedtabs,WebElement drpdwnavailabletabs, WebElement addarrowbtn,WebElement downarrowbtn) { 
    waitforwebelement(drpdwnselectedtabs);
    Select selected = new Select(drpdwnselectedtabs);
    for (WebElement option : selected.getOptions()) {
        if (option.getText().trim().equals(tabName)) {
            option.click();
            downarrowbtn.click(); 
            return;
        }
    }

   waitforwebelement(drpdwnavailabletabs);
    Select available = new Select(drpdwnavailabletabs);

    WebElement addtab = null;
    for (WebElement tab : available.getOptions()) {
        if (tab.getText().trim().equals(tabName)) {
            addtab = tab;
            break;
        }
    }

    if (addtab != null) {
        addtab.click();
        addarrowbtn.click();
    }

    waitforwebelement(drpdwnselectedtabs);
    Select updated = new Select(drpdwnselectedtabs);

    for (WebElement option : updated.getOptions()) {
        if (option.getText().trim().equals(tabName)) {
            option.click();
            downarrowbtn.click();   
            return;
        }
    }
}
	
	
}
	


