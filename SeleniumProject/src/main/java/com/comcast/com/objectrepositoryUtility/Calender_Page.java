package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Calender_Page {
	WebDriver driver;
	@FindBy (id="jscal_field_closingdate")
	private WebElement actdate;
	@FindBy (id="jscal_field_closingdate")
	private WebElement daterequired;
	@FindBy (name="sales_stage")
	private WebElement descriptionbtn;
	@FindBy (xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement savebtn;
	@FindBy(xpath="//td[@id='mouseArea_Opportunity Name']")
	private WebElement Mouseareabtn;
	@FindBy (xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement movetobtn;
	@FindBy (xpath="//a[text()='Sign Out']")
	private WebElement signout;
	
	
	public Calender_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getmovetobtn()
	{
		return movetobtn;
		
	}
	public WebElement getsignout()
	{
		signout.click();
		return signout;
		
	}
	
	public String mouseareabut()
	{
		return Mouseareabtn.getText();
	
		
	}
	public WebElement getActdate() {
		return actdate;
	}
	public WebElement getDaterequired() {
		return daterequired;
	}
	public WebElement getDescriptionbtn() {
		return descriptionbtn;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void clicksvebtn(String sh3,String daterequired,String actdate)
	{
	
		getActdate().sendKeys(actdate);

		getDaterequired().sendKeys(daterequired);;
		getDescriptionbtn().sendKeys(sh3);;
		
	}
	
}
