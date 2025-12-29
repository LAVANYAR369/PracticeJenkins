package com.comcast.com.objectrepositoryUtility;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Create_Phoneno {
	WebDriver driver;
	@FindBy(id="phone")
	private WebElement phonenum;
	public Create_Phoneno (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getPhonenum() {
		return phonenum;
	}
	public void createdPhoneNum(String phoneno)
	{
		phonenum.sendKeys(phoneno);
	}
	

}
