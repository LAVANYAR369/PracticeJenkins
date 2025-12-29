package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Window_Handle {
	@FindBy (id="search_txt")
	private WebElement searchbtn;
	@FindBy(xpath="//input[@name='search']")
	private WebElement clickbt;
	@FindBy(xpath="//a[text()='Competitor']")
	private WebElement selectbtn;
	@FindBy(xpath=("//input[@title='Save [Alt+S]']"))
	private WebElement savebtn;
	
	public Window_Handle(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getClickbt() {
		return clickbt;
	}
	public WebElement getsavebtn(){
		return savebtn;
	}
	public void searchorg(String org,String title)
	{
		searchbtn.sendKeys(org);
		clickbt.click();
		selectbtn.click();
	}

}
