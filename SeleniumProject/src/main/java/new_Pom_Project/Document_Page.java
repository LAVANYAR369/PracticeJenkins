package new_Pom_Project;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Document_Page {
	@FindBy(name="notes_title")
	private WebElement Titletxtbx;
	@FindBy (xpath="//input[@class='crmbutton small save']")
	private WebElement savebtn;
	@FindBy (id="mouseArea_Title")
	private WebElement titlecreated;
	public Document_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	public WebElement getTitlecreated() {
		return titlecreated;
	}
	
	public WebElement getTitletxtbx() {
		return Titletxtbx;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void docTextArea(String title)
	{
		Titletxtbx.sendKeys(title);
		savebtn.click();
	}

}
