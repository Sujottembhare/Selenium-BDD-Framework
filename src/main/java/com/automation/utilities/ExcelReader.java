package com.automation.utilities;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
//File → Workbook → Sheet → Row → Cell → Value
public class ExcelReader {
	
	public String readExcelData(String filepath, String sheetName , int rowNum ,int cellNum) throws IOException {
		FileInputStream fis =new FileInputStream(filepath);  //open the excel file
		Workbook workbook=WorkbookFactory.create(fis);  //read the excel file and create a workbook object
		return workbook.getSheet(sheetName)
				       .getRow(rowNum)
				       .getCell(cellNum)
				       .getStringCellValue();  //return the value of the cell

	}
}
