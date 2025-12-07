package com.utility;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	public static String readParticularData(int i, int j)  {
		
		try {
		File file = new File("C:\\Users\\ZORO\\Downloads\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheet("Sheet1");
		Row row = sheet.getRow(3);
		Cell cell = row.getCell(1);
		DataFormatter dataformat = new DataFormatter();
		String data = dataformat.formatCellValue(cell);
		System.out.println(data);
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
		public static void main(String[] args)  {
			readParticularData(0, 0);
		}
	
public static void writeData() {
	  
	  try {
	   
	  } 
	  
	  catch (Exception e) {
	   e.printStackTrace();
	  }
	 }
}





