package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Ticket_Details {
	@FindBy (name="ticket_title")
	private WebElement titlebt;
	@FindBy (xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement savebt;
	
	public Ticket_Details(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getTitlebt() {
		return titlebt;
	}

	public WebElement getSavebt() {
		return savebt;
	}

	public void Tickets(String title)
	{
		titlebt.sendKeys(title);
		savebt.click();
	}

}
