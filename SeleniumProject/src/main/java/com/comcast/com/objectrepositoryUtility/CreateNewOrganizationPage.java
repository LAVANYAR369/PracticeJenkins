package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewOrganizationPage {
	WebDriver driver;
	@FindBy (xpath="//input[@name='accountname']")
	private WebElement orgname;
	@FindBy(xpath="//select[@name='industry']")
	private WebElement industry;
	@FindBy(xpath="//select[@name='accounttype']")
	private WebElement type;
	@FindBy(id="mouseArea_Organization Name")
	private WebElement verifyorg;
	
	@FindBy(xpath="//input[@class='crmbutton small save']")
	private WebElement savebtn;
	public CreateNewOrganizationPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getverifyorg(){
		return verifyorg;
		}
	public WebElement getsavebtn() {
		return savebtn;
		}
	
	public WebElement getOrgname() {
		return orgname;
	}
	
	
	public WebElement getIndustry() {
		return industry;
	}
	public WebElement getType() {
		return type;
	}
	public void orgdetails(String org,String industry1,String type2)
	{
	orgname.sendKeys(org);
	industry.sendKeys(industry1);
	type.sendKeys(type2);
		
}
	public void accountname(String name)
	{
		orgname.sendKeys(name);
		getsavebtn().click();
		
	}
}
