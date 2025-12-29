package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Oppur_Detail_page {
	@FindBy(name="potentialname")
	private WebElement oppourname;
	
	@FindBy(xpath="(//img[@src='themes/softed/images/select.gif'])[1]")
	private WebElement opRelatedBtn;
	
	public Oppur_Detail_page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getoppourname(String sh2)
	{
		return oppourname;
	}
	public WebElement opRelatedBtn(WebDriver driver)
	{
		return opRelatedBtn;
		
	}
	public String EnterOrgNameAndClick(String sh2)
	{
		oppourname.sendKeys(sh2);
		opRelatedBtn.click();
		return sh2;
	}
}
