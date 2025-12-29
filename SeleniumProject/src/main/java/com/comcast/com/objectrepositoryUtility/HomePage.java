package com.comcast.com.objectrepositoryUtility;

import java.awt.print.PageFormat;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class HomePage {
		WebDriver driver;
		@FindBy(xpath="//a[text()='Organizations']")
		private WebElement orgbtn;
		
		@FindBy(xpath = "//img[@title='Create Organization...']")
		private WebElement plusbtn;
		@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
		private WebElement signImg;
		@FindBy(xpath="//a[text()='Contacts']")
		private WebElement contactbtn;
		@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
		private WebElement createcontactbtn;
		@FindBy(id="qccombo")
		private WebElement quickcreatedp;
		@FindBy(xpath="(//option[@value='ProjectTask'])[1]")
		private WebElement selectProOP;
		@FindBy(xpath="//a[text()='Documents']")
		private WebElement documentbtn;
		@FindBy(xpath="//img[@title='Create Document...']")
		private WebElement documentcreatebtn;
		 public void setNewProjectTask()
		 {
			 quickcreatedp.click();
			 selectProOP.click();
		 }
		
		public WebElement getContactbtn() {
			return contactbtn;
		}
		public WebElement getQuickcreatedp() {
			return quickcreatedp;
		}
		public WebElement getSignout() {
			return signout;
		}
		public WebElement getContactLink()
		{
			return contactbtn;
		}
		public WebElement getCreatecontactbtn()
		{
			return createcontactbtn;
		}
		public WebElement getSignImg() {
			return signImg;
		}
		@FindBy(xpath="//a[text()='Sign Out']")
		private WebElement signout;
		
		public HomePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		public WebElement getOrgbtn() {
			return orgbtn;
		}

		public WebElement getPlusbtn() {
			return plusbtn;
		}
		public WebElement getSign() {
			return signout;
		} 
		
public WebElement getDocumentbtn() {
			return documentbtn;
		}

		public void setDocumentbtn(WebElement documentbtn) {
			this.documentbtn = documentbtn;
		}

		public WebElement getDocumentcreatebtn() {
			return documentcreatebtn;
		}

		public void setDocumentcreatebtn(WebElement documentcreatebtn) {
			this.documentcreatebtn = documentcreatebtn;
		}

public void setOgan()
{
	
	orgbtn.click();
	plusbtn.click();
}
public void setcontact()
{
	contactbtn.click();
	createcontactbtn.click();
	
}
public void document()
{
	documentbtn.click();
	documentcreatebtn.click();
}
public void signout()
{
	signout.click();
}
	
}
