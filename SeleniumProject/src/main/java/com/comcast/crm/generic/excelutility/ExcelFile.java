
package com.comcast.crm.generic.excelutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFile {
	public String getDataFromExcel(String sheetName, int rowNum, int cellNum) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./Commondata/vtigerorgtest.xlsx");
	Workbook wb= WorkbookFactory.create(fis);
	String data=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
	wb.close();
	return data;
		
	}
	
	
	public int getRowCount(String sheetName) throws Throwable
	{
		FileInputStream fis1=new FileInputStream("./vtigerorgtest.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		int rowCount= wb.getSheet(sheetName).getLastRowNum();
		return rowCount;
		
	}
	
	public void setDataIntoExcel(String sheetName,int rowno,int cellno,String data) throws Throwable
	{
		FileInputStream fis2=new FileInputStream("./vtigerorgtest.xlsx");
		Workbook wb= WorkbookFactory.create(fis2);
		wb.getSheet(sheetName).getRow(rowno).getCell(cellno).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./vtigerorgtest.xlsx");
		wb.write(fos);
		wb.close();
		
	}

}
