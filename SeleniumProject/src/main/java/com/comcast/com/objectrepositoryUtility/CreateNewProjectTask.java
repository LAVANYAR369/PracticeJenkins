package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewProjectTask {
	WebDriver driver;
	@FindBy (xpath="//input[@name='projecttaskname']")
	private WebElement Tasknametxt;
	@FindBy (name="assigned_user_id")
	private WebElement RelatedToBtn;
	
	public CreateNewProjectTask(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	public WebElement getTasknametxt() {
		return Tasknametxt;
	}

	public WebElement getRelatedToBtn() {
		return RelatedToBtn;
	}
	public void setdata(String sh2)
	{
		Tasknametxt.sendKeys(sh2);
		RelatedToBtn.click();
		
	}
	

}
