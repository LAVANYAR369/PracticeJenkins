package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Vtiger_Save_Page {
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	@FindBy (xpath = "//span[@class='dvHeaderText']")
	private WebElement headerText;
	
	public Vtiger_Save_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getsavebtn()
	{
		return savebtn;
		
	}
	public WebElement getheaderText()
	{
		return headerText;
		
	}
	public String verifyheader()
	{
		return headerText.getText();
	}
	public void setSavebtn()
	{
		savebtn.click();
	}
}