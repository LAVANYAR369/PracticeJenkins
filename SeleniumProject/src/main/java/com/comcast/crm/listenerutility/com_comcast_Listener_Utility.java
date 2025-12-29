package com.comcast.crm.listenerutility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Baseclass.Comcast_CRM_BaseTest;

public class com_comcast_Listener_Utility implements ITestListener, ISuiteListener{
	public ExtentReports reports;
	public ExtentTest test;
	public void onStart(ISuite suite)
	{
		System.out.println("report configuration");
		String date=new Date().toString().replace(" ", "_").replace(":", "_");

	//spark report config
	ExtentSparkReporter spark=new ExtentSparkReporter("./Report/report1_"+date+".html");
	spark.config().setDocumentTitle("sparkHTMLreport");
	spark.config().setReportName("lowlevelreport");
	spark.config().setTheme(Theme.DARK);
	//add environment information and create test
	reports=new ExtentReports();
	reports.attachReporter(spark);
	reports.setSystemInfo("os", "windows 10");
	reports.setSystemInfo("browser", "chrome");
	
	}
	public void onFinish(ISuite suite)
	{
		System.out.println("report configuration backup");
		reports.flush();
	}
	public void onTestStart(ITestResult result)
	{
		test=reports.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,result.getMethod().getMethodName()+"***Start***");
	}
	public void onTestSucces(ITestResult result)
	{
		System.out.println("****"+result.getMethod().getMethodName()+"***end***");
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}
	public void onTestFailure(ITestResult result)
	{
		//String testName=result.getMethod().getMethodName();
		String fname=result.getMethod().getMethodName();
		TakesScreenshot ts=(TakesScreenshot)Comcast_CRM_BaseTest.sdriver;
		String src=ts.getScreenshotAs(OutputType.BASE64);
		String date=new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(src,fname+""+date);
		test.log(Status.FAIL, result.getMethod().getMethodName()+"=====failed======");
	
	}
	
	public void onTestSkipped(ITestResult result)
	{
		
	}
	public void onTestFailedWithSuccessPercentage(ITestResult result)
	{
	
	}
	
	

}
