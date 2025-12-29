package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Taskname_verify {
	WebDriver driver;
	@FindBy (xpath="//span[text()='create new project task")
	private WebElement verifybtn;
	
	@FindBy (xpath="//span[text()='create new project task']")
	private WebElement VerifyTNBtn;
	
	public Taskname_verify(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getVerifybtn() {
		return verifybtn;
	}
	

	public void setVerifybtn() {
		verifybtn.click();
	}
	public String verifyTaskName()
	{
		return VerifyTNBtn.getText();
	}

}
