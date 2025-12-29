package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Child_Window_Org {
	WebDriver driver;
	@FindBy(id="search_txt")
	private WebElement searchbtn;
	@FindBy(xpath="//input[@type='button']")
	private WebElement Entertxt;
	@FindBy(xpath="//a[text()='pinnacle']")
	private WebElement clickselect;
	@FindBy(name="opportunity_type")
	private WebElement orgtype;
	
	public Child_Window_Org(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getorgtype(WebElement sel)
	{
		orgtype.click();
		return sel;
		
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getEntertxt() {
		return Entertxt;
	}

	public WebElement getClickselect() {
		return clickselect;
	}
	
	
	public void performactiononchildwin(String sh2)
	{
		getSearchbtn().sendKeys(sh2);
		getEntertxt().click();
		getClickselect().click();
	}
}
