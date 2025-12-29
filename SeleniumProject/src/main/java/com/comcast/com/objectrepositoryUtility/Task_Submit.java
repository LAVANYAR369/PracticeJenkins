package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Task_Submit {
	WebDriver driver;
	@FindBy (xpath="//input[@type='submit']")
	private WebElement submitbtn;
	
	public Task_Submit(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getSubmitbtn() {
		return submitbtn;
	}

	public void setSubmitbtn() {
	
		submitbtn.click();
	}
	
}
