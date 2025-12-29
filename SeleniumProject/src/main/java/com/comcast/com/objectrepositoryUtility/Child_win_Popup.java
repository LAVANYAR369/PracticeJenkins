package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Child_win_Popup {
	WebDriver driver;
	@FindBy (linkText = "tek pyramid")
	 private WebElement clickbtn;
	
	public Child_win_Popup(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	

	public WebElement getClickbtn() {
		return clickbtn;
	}
	
	public void setClickbtn()
	{
		clickbtn.click();
	}
}
