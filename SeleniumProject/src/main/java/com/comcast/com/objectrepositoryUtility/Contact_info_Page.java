package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact_info_Page {
	WebDriver driver;
	@FindBy(name="lastname")
	private WebElement lastname;
	@FindBy(xpath="(//input[@name='button'])[1]")
	private WebElement saveBtn;
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement verify;
	@FindBy (xpath="//input[@name='support_start_date']")
	private WebElement startdate;
	@FindBy(id="jscal_field_support_end_date")
	private WebElement enddate;
	@FindBy(xpath="//input[@class='crmButton small save']")
	private WebElement Datesavebtn;
	@FindBy(xpath="//img[@id='jscal_trigger_support_start_date']")
	private WebElement sdate;
	@FindBy(xpath="//img[@'jscal_trigger_support_end_date']")
	private WebElement edate;
	
	public Contact_info_Page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getverify()
	{
		return verify;
	}
	public WebElement getLastName()
	{
		return lastname;
	}
	public WebElement getsavebtn()
	{
		return saveBtn;
	}
	
	
	public WebElement getStartdate() {
		return startdate;
	}
	
	
	public WebElement getEnddate() {
		return enddate;
	}
	
	
	public WebElement getDatesavebtn() {
		return Datesavebtn;
	}
	
	
	public   void contactname(String getdata1,String startDate1,String endDate1)
	{
		lastname.sendKeys(getdata1);
		startdate.clear();
	    startdate.sendKeys(startDate1);

	    enddate.clear();
	    enddate.sendKeys(endDate1);
	    saveBtn.click();
		
	}
	
	public void contactname1(String lname)
	{
		lastname.sendKeys(lname);
		saveBtn.click();
	}
}