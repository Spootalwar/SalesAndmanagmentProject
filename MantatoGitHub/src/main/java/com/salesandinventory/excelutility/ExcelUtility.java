package com.salesandinventory.excelutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String readthedatafromexcel(String sheet,int row,int cell) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./testdata/Projectcrd.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
		
	}

}
