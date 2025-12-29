package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Vtiger_Login_Page {
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	public Vtiger_Login_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	public void setLogin(String username,String Password)
	{
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(Password);
		loginBtn.click();
	}

}
