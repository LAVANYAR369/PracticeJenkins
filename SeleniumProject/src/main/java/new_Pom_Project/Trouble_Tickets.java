package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Trouble_Tickets {
	@FindBy(xpath="//a[text()='Trouble Tickets']")
	private WebElement ttlink;
	@FindBy(xpath="//img[@title='Create Ticket...']")
	private WebElement ttbtn;
	public Trouble_Tickets(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getTtlink() {
		return ttlink;
	}
	public WebElement getTtbtn() {
		return ttbtn;
	}
	public void createTroubleTckt()
	{
		ttlink.click();
		ttbtn.click();
	}

}
