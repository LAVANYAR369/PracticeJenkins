package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Vtiger_Oppur_Link_Click {
	WebDriver driver;
	@FindBy(xpath="//a[text()='Opportunities']")
	private WebElement oppourlnk;
	@FindBy(xpath="//img[@title='Create Opportunity...']")
	private WebElement oppourbtn;
	
	public Vtiger_Oppur_Link_Click(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getOppourlnk() {
		return oppourlnk;
	}


	public WebElement getOppourbtn() {
		return oppourbtn;
	}
	public void clickOnOppLink()
	{
		oppourlnk.click();
		oppourbtn.click();
	}

}
