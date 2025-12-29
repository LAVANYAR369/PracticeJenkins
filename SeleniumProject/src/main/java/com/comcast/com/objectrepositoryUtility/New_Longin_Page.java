package com.comcast.com.objectrepositoryUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.excelutility.ExcelFile;
import com.comcast.crm.generic.fileutility.Propertiesfile;

import webDriverUtility.WebDriverUtility;

public class New_Longin_Page {
	WebDriver driver;
	private WebDriverUtility wdu=new WebDriverUtility();
	 private Propertiesfile pf = new Propertiesfile();
	 private ExcelFile ef = new ExcelFile();
	
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	public New_Longin_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Busniess logic method
	
	public void setLoginFromProperties(Propertiesfile pf) throws Throwable
	{
		String username = pf.getDataFromPropertiesFile("username");
		String password = pf.getDataFromPropertiesFile("password");

		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}

	

}


