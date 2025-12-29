package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SavePage {
	WebDriver driver;
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	public SavePage()
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getsavebtn()
	{
		return savebtn;
		
	}
	public void button()
	{
		savebtn.click();
	}
	

}
