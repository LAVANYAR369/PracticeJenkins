package com.comcast.com.objectrepositoryUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import javaUtility.Java_Utility_Test;



public class DatePage {
	Java_Utility_Test jut=new Java_Utility_Test();
	
	WebDriver driver;
	@FindBy (name="support_start_date")
	private WebElement startdate;
	@FindBy(name="support_end_date")
	private WebElement enddate;
	@FindBy(xpath="//input[@class='crmButton small save']")
	private WebElement savebtn;
	
	
	public DatePage(WebDriver driver)
	{	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getactdate1()
	{
		return startdate;
	}
	public WebElement getsavebtn()
	{
		return savebtn;
	
	}
	
	
	public WebElement getexpdate1()
	{
		return enddate;
	}
	public void setDate(String startDate, String endDate) throws InterruptedException
	{
		Thread.sleep(2000);
	    startdate.clear();
	    startdate.sendKeys(startDate);

	    enddate.clear();
	    enddate.sendKeys(endDate);

	    savebtn.click();
	}

	
		
		 
		}
	

