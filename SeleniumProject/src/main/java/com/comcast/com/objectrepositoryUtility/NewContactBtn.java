package com.comcast.com.objectrepositoryUtility;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewContactBtn {
	WebDriver driver;
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement contactbtn;
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastnamebtn;
	@FindBy(xpath="//td[@id='mouseArea_Organization Name']")
	private WebElement titlebtn;
	@FindBy(xpath="//img[@title='Select']")
	private WebElement lookupimg;
	@FindBy(xpath="//input[@id='search_txt']")
	private WebElement sendorgname;
	@FindBy(xpath="//textarea[@name='ship_street']")
	private WebElement shipadd;
	@FindBy(xpath="//input[@name='accountname']")
	private WebElement orgbtn;
	
	public NewContactBtn(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement getContactbtn() {
		return contactbtn;
	}
	public WebElement getOrgbtn() {
		return orgbtn;
	}
	public WebElement getShipadd() {
		return shipadd;
	}
	public WebElement getlookupimg() {
		return lookupimg;
	}
	public WebElement getorgname() {
		return sendorgname;
	}
	public WebElement getLastnamebtn() {
		return lastnamebtn;
	}
	public WebElement getTitlebtn() {
		return titlebtn;
	}
	
	public void getdetails(String lastname,String oname,String address) throws InterruptedException
	{
		//contactbtn.click();
	
		orgbtn.sendKeys(lastname);
		Thread.sleep(2000);
		shipadd.sendKeys(address);
		lookupimg.click();
		//sendorgname.sendKeys(oname);
		
		
	}
	
	
	

}
