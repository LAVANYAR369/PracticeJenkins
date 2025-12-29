package com.comcast.flipkart.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;



public class Baseclass_flipkart{
	
	public WebDriver driver=null;
	public Flipkart_Properties fp=new Flipkart_Properties();
	@BeforeClass
	public void conficBC() throws Throwable
	{
		System.out.println("launch the browser");
	String Browser="browser";
	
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

	}
	@BeforeMethod
	public void configBM() throws Throwable
	{
		
		String Browser=fp.readDataFromProperties("browser");
		String Url=fp.readDataFromProperties("url");
		driver.get(Url);
		driver.manage().window().maximize();
	}
	
//	  @AfterClass public void configAC() {
//	  System.out.println("To perform close browser"); driver.quit(); }
	 
}