package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Oppou_Child_Window_Handling {
	WebDriver driver;
	@FindBy(id="search_txt")
	private WebElement searchbtn;
	@FindBy(xpath="//input[@type='button']")
	private WebElement Entertxt;
	@FindBy(xpath="//a[text()='createOrgTest']")
	private WebElement selectOrgName;
	
	public Oppou_Child_Window_Handling(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getSearchbtn() {
		return searchbtn;
	}
	public WebElement getselctOrgName() {
		return selectOrgName ;
	}

	public WebElement getEntertxt() {
		return Entertxt;
	}
	public void performactiononchildwin(String oppurname)
	{
		searchbtn.sendKeys(oppurname);
		Entertxt.click();
		selectOrgName.click();
	}
	

}
