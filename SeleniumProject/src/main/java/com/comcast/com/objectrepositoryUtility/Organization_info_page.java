package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organization_info_page {

	WebDriver driver;
	@FindBy(name="accountname")
	private WebElement orgnametxt;
	@FindBy(xpath="//input[@class='crmbutton small save']")
	private WebElement savebtn;
	@FindBy(name="ship_street")
	private WebElement shippingaddress;
	@FindBy(id="phone")
	private WebElement phonenum;
	
	public Organization_info_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getorganizationdata()
	{
		return orgnametxt;
	}
	public WebElement getPhonenum() {
		return phonenum;
	}
	public WebElement getsavebtn()
	{
		return savebtn;
	}
	public WebElement getshippingaddress()
	{
		return shippingaddress;
	}
	public void setorgdata(String orgname,String address,String phoneno)
	{
		orgnametxt.sendKeys(orgname);
		shippingaddress.sendKeys(address);
		phonenum.sendKeys(phoneno);
		savebtn.click();

	}
	public void setorgdata1(String orgname,String address)
	{
		orgnametxt.sendKeys(orgname);
		shippingaddress.sendKeys(address);
		savebtn.click();

	}

}
