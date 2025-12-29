package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class More_Link {
	@FindBy(xpath="//a[text()='More']")
	private WebElement morebtn;
	@FindBy(xpath="//a[@name='Integration']")
	private WebElement integrationlk;
	@FindBy (xpath="//a[text()='How to use Gmail Bookmarklet?']")
	private WebElement gmail;
	@FindBy(xpath="//a[text()='How to use Gmail Bookmarklet?']")
	private WebElement gmailbooklet;
	public More_Link(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getMorebtn() {
		return morebtn;
	}
	public WebElement getIntergrationlk() {
		return integrationlk;
	}
	public WebElement getGmail() {
		return gmail;
		
	}
	public WebElement getGmailLink() {
		return gmailbooklet;
	}
	public void moreoption()
	{
		getMorebtn().click();;
		getIntergrationlk().click();
		getGmail().click();
		
	}

}
