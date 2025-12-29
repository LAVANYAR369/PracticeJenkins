package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Verify_orgname {
	WebDriver driver=null;
	@FindBy (id="mouseArea_Organization Name")
	private WebElement verifyname;
	
	public Verify_orgname (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getverifyname()
	{
		return verifyname;
		
	}

}
