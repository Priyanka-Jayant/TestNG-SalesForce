package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class MyProfilePage extends BasePage{
	
	
	public MyProfilePage(WebDriver driver) {
		super(driver);	
	}

	@FindBy(xpath="//a[@class='contactInfoLaunch editLink']//img[@title='Edit Profile']")
	WebElement editcontact;
	
	@FindBy(xpath="//iframe[@id='contactInfoContentId']")
	WebElement iframe;
	
	@FindBy(xpath="//a[contains(text(),'About')]")
	WebElement abouttab;
	
	@FindBy(id="lastName")
	WebElement updatelastname;
	
	@FindBy (xpath="//input[@value='Save All']")
	WebElement abouttabsave;
	
	@FindBy(id="tailBreadcrumbNode")
	WebElement updatedlastname;
	
	@FindBy (xpath="//span[text()='Post']")
	WebElement postlinkclick;
	
	@FindBy (xpath="//iframe[contains(@class,'cke_wysiwyg_frame')]")
    WebElement postframe;
	
	@FindBy(xpath="//body[contains(@role,'textbox')]")
	WebElement texttopost;
	
	@FindBy(id="publishersharebutton")
	WebElement postsharebtn;
	
	@FindBy(xpath="//span[text()='File']")
	WebElement filelink;
	//By filelink = By.xpath("//span[text()='File']");
	
	@FindBy(id="chatterUploadFileAction")
	WebElement uploadfile;
	//By uploadfile = By.id("chatterUploadFileAction");
	
	@FindBy(id="chatterFile")
	WebElement choosefile;
	//By choosefile = By.id("chatterFile");
	
	@FindBy(className="chatter-photo")
	WebElement profilephoto;
	
	@FindBy(xpath="//a[text()='Add Photo']")
	WebElement addphoto;
	
	@FindBy(xpath="//iframe[contains(@id,'uploadPhotoContentId')]")
	WebElement addphotoframe;
	
	By choosephoto = By.id("j_id0:uploadFileForm:uploadInputFile");
	
	By uploadbtn = By.id("j_id0:uploadFileForm:uploadBtn");
		
	@FindBy(className="imgCrop_selArea")
	WebElement cropimage;
	
	By finalsavebtn = By.id("j_id0:j_id7:save");
	
		
		public void clickeditcontact() {
		waitforwebelement(editcontact);
		editcontact.click();		
		}		
		
		public String getPhotoSrc() {
		    return profilephoto.getAttribute("src");
		}
		
	public void switchtoaboutabframe() {	
		 driver.switchTo().frame(iframe); 
		//switchToFrame1(iframe,5);
	}
	public void clickabouttab() {
		waitforwebelement(abouttab);
		abouttab.click();
	}
	public void updateLastname(String strlastname) {
		waitforwebelement(updatelastname);
		updatelastname.clear();
		updatelastname.sendKeys(strlastname);		
	}		
	
	public void abouttabclicksave() {
		waitforwebelement(abouttabsave);
		abouttabsave.click();
	}
	
	public String verifylastname() {
		waitforwebelement(updatedlastname);
		return updatedlastname.getText().trim();
	}
	
	public void switchtodefault() {
		driver.switchTo().defaultContent();
	}
	
	public void clickpostlink() {
		waitforwebelement(postlinkclick);
		postlinkclick.click();
	}
	
	public void switchtopostframe() {
		switchToFrame(postframe);
		
	}
	
	public void texttopost(String txtmessage) {
		waitforwebelement(texttopost);
		texttopost.sendKeys(txtmessage);
		
	}
	
	public void sharebtn() {
		waitforwebelement(postsharebtn);
		postsharebtn.click();
	}
	
	public void filelinkclick()  {
		waitforwebelement(filelink);
		filelink.click();
		System.out.println("Clicked on file link");
	}
	
	public void clickuploadfile() throws InterruptedException {
		waitforwebelement(uploadfile);
		uploadfile.click();
	    System.out.println("Clicked on clickuploadfile");
	}

	
	public void clickchoosefile(String strfilepath) {
		waitforwebelement(choosefile);
		choosefile.sendKeys(strfilepath);
		System.out.println("Clicked on chosefile");
		
	}
	
	public void changeprofilephoto() {
		waitforwebelement(profilephoto);
		Actions action=new Actions(driver);
		action.moveToElement(profilephoto).build().perform();	
	    waitforwebelement(addphoto);
	    addphoto.click();
	    System.out.println("hover and Clicked Add Photo");
	}	
	
	public void profilephotoframe() {
		driver.switchTo().frame(addphotoframe);		
		System.out.println("add photo frame");
	}
	
	public void choosephotofromsystem(String strphotopath) {	
		WebElement choosePhotoinput = findElement(choosephoto);
		choosePhotoinput.sendKeys(strphotopath);
		System.out.println("choose photo from system");
	}
	
	public void uploadsavebtn() {
		clickElement(uploadbtn);
		System.out.println("upload save btn");
	}
	
	public void croppingimage(int xOffset, int yOffset) {
		waitforwebelement(cropimage);
		Actions cropimg=new Actions(driver);
		cropimg.clickAndHold(cropimage).moveByOffset(xOffset,yOffset).release().perform();	
		System.out.println("cropping image");		
	}
	
	public void lastsavebtnforprofilephoto() {
		clickElement(finalsavebtn);
		System.out.println("profilephoto uploaded successfully.");
	}
	
}


