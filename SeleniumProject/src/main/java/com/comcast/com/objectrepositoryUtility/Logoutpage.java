	package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import webDriverUtility.WebDriverUtility;

public class Logoutpage {
	
	WebDriver driver;
	WebDriverUtility wdu=new WebDriverUtility();
	@FindBy (xpath="//a[text()='Sign Out']")
	private WebElement logoutbtn;
	@FindBy(xpath = "(//td[@valign='bottom'])[2]")
	private WebElement logimg;
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement movetobtn;
	
	public Logoutpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getLogimg() {
		return logimg;
	}
	public WebElement getLogoutbtn() {
		return logoutbtn;
	}
	public WebElement getMovetobtn() {
		return movetobtn;
	}

	
	public void logoutFromApp() {
		wdu.moveToElement(driver, movetobtn);
		//logimg.click();
		logoutbtn.click();
		
	}
	
	
}
