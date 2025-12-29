package com.comcast.com.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Oppourtunity_Page_Test {
	WebDriver driver;
	@FindBy(xpath="//a[text()='Opportunities']")
	private WebElement oppourlnk;
	@FindBy(xpath="//img[@title='Create Opportunity...']")
	private WebElement oppourbtn;
	@FindBy(name="potentialname")
	private WebElement orgname;
	@FindBy(xpath="//img[@alt='Select'])[1]")
	private WebElement orgnameenterbtn;
	
	@FindBy(xpath="//img[@alt='Select'])[1]")
	private WebElement clickopt;
	
	
	public Oppourtunity_Page_Test(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getorgnameenterbtn()
	{
		return clickopt;
		
	}
public WebElement getclickopt()
{
	return clickopt;
}
	public WebElement getOppourlnk() {
		return oppourlnk;
	}


	public WebElement getOppourbtn() {
		return oppourbtn;
	}


	public WebElement getOrgname() {
		return orgname;
	}
	public void setOrgDetail(String sh4)
	{
		oppourlnk.click();
		oppourbtn.click();
		orgnameenterbtn.click();
		orgname.sendKeys(sh4);

	}

}
