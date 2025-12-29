package com.comcast.flipkart.ObjectRepository;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Flipkart_Excel {
	public String ReadDataFromExcel(String sheetname,int rowcount,int columncount) throws Throwable {
	FileInputStream fis=new FileInputStream("./Filpkart_Excel_Data/flipkart.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	String data=wb.getSheet(sheetname).getRow(rowcount).getCell(columncount).toString();

	return data;
		
	    	}
	public void setDataIntoExcel(String sheetName,int rowno,int cellno,String data) throws Throwable
	{
		FileInputStream fis2=new FileInputStream("./Filpkart_Excel_Data/flipkart.xlsx");
		Workbook wb= WorkbookFactory.create(fis2);
		wb.getSheet(sheetName).getRow(rowno).getCell(cellno).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./vtigerorgtest.xlsx");
		wb.write(fos);
		wb.close();
		
	}
	public void setDataIntoExcel1(String sheetName, int rowNum, int cellNum, String data) throws Exception {

	    FileInputStream fis = new FileInputStream("./Filpkart_Excel_Data/flipkart.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sheet = wb.getSheet(sheetName);

	    // ✅ Create row if not present
	    Row row = sheet.getRow(rowNum);
	    if (row == null) {
	        row = sheet.createRow(rowNum);
	    }

	    // ✅ Create cell if not present
	    Cell cell = row.getCell(cellNum);
	    if (cell == null) {
	        cell = row.createCell(cellNum);
	    }

	 
	    cell.setCellValue(data);

	    FileOutputStream fos = new FileOutputStream("./Filpkart_Excel_Data/flipkart.xlsx");
	    wb.write(fos);
	    wb.close();
	}
	public void Takesscreenshot(WebDriver driver,String fileName) throws Throwable
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src= ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Filpkart_Excel_Data/product3.png");
		FileUtils.copyFile(src, dest);
		
	}

}
	           



