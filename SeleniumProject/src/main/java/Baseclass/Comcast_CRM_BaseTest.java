package Baseclass;

import java.io.IOException;

import org.apache.poi.ss.formula.functions.FinanceLib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;



import com.comcast.com.objectrepositoryUtility.Login_Page;
import com.comcast.com.objectrepositoryUtility.Logoutpage;
import com.comcast.crm.generic.databaseutility.DatabaseUtility;
import com.comcast.crm.generic.excelutility.ExcelFile;
import com.comcast.crm.generic.fileutility.Propertiesfile;

import javaUtility.Java_Utility_Test;
import webDriverUtility.WebDriverUtility;

public class Comcast_CRM_BaseTest{
	public DatabaseUtility dlib=new DatabaseUtility();
	public ExcelFile elib=new ExcelFile();
	public Propertiesfile plib=new Propertiesfile();
	public Java_Utility_Test jlib=new Java_Utility_Test();
	public WebDriverUtility wdu=new WebDriverUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver;
	

	@BeforeSuite
	public void configbs()
	{
		System.out.println("==Connect to DB, and Report Configuration");
	
	}
	
	
	@BeforeClass
	public void conficBC() throws Throwable
	{
		System.out.println("launch the browser");
	String Browser=
		plib.getDataFromPropertiesFile("browser");
		if(Browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (Browser.equals("firefox")) {
			driver=new FirefoxDriver();
			
		}
		else if (Browser.equals("edge")) {
			driver=new EdgeDriver();
			
		}
		else
		{
			driver=new ChromeDriver();
		}
		sdriver=driver;
	}
	@BeforeMethod
	public void configBM() throws Throwable
	{
		System.out.println("login to application");
		String url=plib.getDataFromPropertiesFile("url");
		String Username=plib.getDataFromPropertiesFile("USERNAME");
		String Password=plib.getDataFromPropertiesFile("PASSWORD");

		Login_Page lp=new Login_Page(driver);
		lp.setLogin(url,Username, Password);
	}
	@AfterMethod
	public void configAM() throws InterruptedException
	{
		System.out.println("To Perform Logout operation");
		Logoutpage lop=new Logoutpage(driver);
		Thread.sleep(2000);
		lop.logoutFromApp();
		
		}
@AfterClass
public void configAC()
{
	System.out.println("To perform close browser");
	driver.quit();
}
@AfterSuite
public void configAS()
{
	System.out.println("To perform close database connection and Reportbackup");
	
}
}
