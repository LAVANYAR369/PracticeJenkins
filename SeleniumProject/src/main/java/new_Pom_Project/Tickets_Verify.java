package new_Pom_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.excelutility.ExcelFile;
import com.comcast.crm.generic.fileutility.Propertiesfile;

import javaUtility.JavaUtilityTest;
import webDriverUtility.WebDriverUtility;

public class Tickets_Verify {
	@FindBy(xpath="//td[@class='dvtCellInfo']")
	private WebElement tckinfn;
	
	public Tickets_Verify(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement gettckinfn()
	{
		return tckinfn;
		
	}
	
	
	

}
